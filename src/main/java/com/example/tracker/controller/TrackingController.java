package com.example.tracker.controller;

import java.net.URI;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriUtils;

import com.example.tracker.model.EventType;
import com.example.tracker.model.MessageRecord;
import com.example.tracker.service.TrackingService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/track")
public class TrackingController {

  private static final byte[] ONE_BY_ONE_GIF = {
      71, 73, 70, 56, 57, 97, 1, 0, 1, 0, -128, 0, 0, 0, 0, 0, -1, -1, -1, 33,
      -7, 4, 1, 0, 0, 1, 0, 44, 0, 0, 0, 0, 1, 0, 1, 0, 0, 2, 2, 68, 1, 0, 59
  };

  private final TrackingService trackingService;

  public TrackingController(TrackingService trackingService) {
    this.trackingService = trackingService;
  }

  @GetMapping(value = "/pixel/{messageId}.gif", produces = MediaType.IMAGE_GIF_VALUE)
  public ResponseEntity<byte[]> trackOpen(@PathVariable UUID messageId, HttpServletRequest request) {
    trackingService.recordEvent(messageId, EventType.OPEN, request.getHeader("User-Agent"),
        request.getRemoteAddr());
    return ResponseEntity.ok()
        .cacheControl(CacheControl.noCache())
        .body(ONE_BY_ONE_GIF);
  }

  @GetMapping("/click/{messageId}")
  public ResponseEntity<Void> trackClick(@PathVariable UUID messageId, @RequestParam(name = "url", required = false) String url,
      HttpServletRequest request) {
    trackingService.recordEvent(messageId, EventType.CLICK, request.getHeader("User-Agent"),
        request.getRemoteAddr());

    Optional<MessageRecord> messageRecord = trackingService.findMessage(messageId);
    String resolvedUrl = url;
    if ((resolvedUrl == null || resolvedUrl.isBlank()) && messageRecord.isPresent()) {
      resolvedUrl = messageRecord.get().getTargetUrl();
    }
    if (resolvedUrl == null || resolvedUrl.isBlank()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    String decoded = UriUtils.decode(resolvedUrl, "UTF-8");
    HttpHeaders headers = new HttpHeaders();
    headers.setLocation(URI.create(decoded));
    return new ResponseEntity<>(headers, HttpStatus.FOUND);
  }
}
