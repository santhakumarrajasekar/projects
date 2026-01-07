package com.example.tracker.dto;

import java.util.UUID;

public class SendMessageResponse {

  private UUID messageId;

  private TrackingSnippet tracking;

  public SendMessageResponse(UUID messageId, TrackingSnippet tracking) {
    this.messageId = messageId;
    this.tracking = tracking;
  }

  public UUID getMessageId() {
    return messageId;
  }

  public TrackingSnippet getTracking() {
    return tracking;
  }
}
