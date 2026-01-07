package com.example.tracker.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.tracker.dto.InteractionDetailResponse;
import com.example.tracker.dto.InteractionSummaryResponse;
import com.example.tracker.dto.SendMessageRequest;
import com.example.tracker.dto.SendMessageResponse;
import com.example.tracker.service.InteractionService;
import com.example.tracker.service.MessageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/messages")
@Validated
public class MessageController {

  private final MessageService messageService;
  private final InteractionService interactionService;

  public MessageController(MessageService messageService, InteractionService interactionService) {
    this.messageService = messageService;
    this.interactionService = interactionService;
  }

  @PostMapping("/send")
  @ResponseStatus(HttpStatus.CREATED)
  public SendMessageResponse send(@Valid @RequestBody SendMessageRequest request) {
    return messageService.sendMessage(request);
  }

  @GetMapping
  public List<InteractionSummaryResponse> list() {
    return interactionService.listInteractions();
  }

  @GetMapping("/{messageId}")
  public InteractionDetailResponse detail(@PathVariable UUID messageId) {
    try {
      return interactionService.getInteraction(messageId);
    } catch (IllegalArgumentException exception) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, exception.getMessage(), exception);
    }
  }
}
