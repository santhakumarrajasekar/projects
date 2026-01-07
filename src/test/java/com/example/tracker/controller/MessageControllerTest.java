package com.example.tracker.controller;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.tracker.dto.InteractionDetailResponse;
import com.example.tracker.dto.InteractionSummaryResponse;
import com.example.tracker.dto.SendMessageResponse;
import com.example.tracker.dto.TrackingSnippet;
import com.example.tracker.model.Channel;
import com.example.tracker.service.InteractionService;
import com.example.tracker.service.MessageService;

@WebMvcTest(MessageController.class)
class MessageControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private MessageService messageService;

  @MockBean
  private InteractionService interactionService;

  @Test
  void listReturnsInteractions() throws Exception {
    UUID messageId = UUID.randomUUID();
    InteractionSummaryResponse response = new InteractionSummaryResponse(
        messageId,
        Channel.EMAIL,
        "person@example.com",
        "Status update",
        OffsetDateTime.parse("2024-07-10T10:15:30Z"),
        2,
        OffsetDateTime.parse("2024-07-10T10:20:00Z")
    );
    given(interactionService.listInteractions()).willReturn(List.of(response));

    mockMvc.perform(get("/api/messages"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(messageId.toString()))
        .andExpect(jsonPath("$[0].eventCount").value(2));
  }

  @Test
  void detailReturnsInteraction() throws Exception {
    UUID messageId = UUID.randomUUID();
    InteractionDetailResponse response = new InteractionDetailResponse(
        messageId,
        Channel.SMS,
        "+123456789",
        null,
        "Follow-up",
        null,
        null,
        "Transcript text",
        "Summary text",
        120,
        null,
        OffsetDateTime.parse("2024-07-10T11:00:00Z"),
        List.of()
    );
    given(interactionService.getInteraction(messageId)).willReturn(response);

    mockMvc.perform(get("/api/messages/{id}", messageId))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.channel").value("SMS"))
        .andExpect(jsonPath("$.transcript").value("Transcript text"));
  }

  @Test
  void sendReturnsTrackingSnippet() throws Exception {
    UUID messageId = UUID.randomUUID();
    SendMessageResponse response = new SendMessageResponse(
        messageId,
        new TrackingSnippet("http://pixel", "http://click", "<img/>")
    );
    given(messageService.sendMessage(org.mockito.ArgumentMatchers.any())).willReturn(response);

    mockMvc.perform(post("/api/messages/send")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{" +
                "\"channel\":\"EMAIL\"," +
                "\"recipient\":\"person@example.com\"," +
                "\"subject\":\"Hello\"," +
                "\"body\":\"Content\"" +
                "}"))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.messageId").value(messageId.toString()))
        .andExpect(jsonPath("$.tracking.openPixelUrl").value("http://pixel"));
  }
}
