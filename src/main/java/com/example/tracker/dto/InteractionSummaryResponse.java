package com.example.tracker.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.example.tracker.model.Channel;

public class InteractionSummaryResponse {

  private UUID id;
  private Channel channel;
  private String recipient;
  private String subject;
  private OffsetDateTime createdAt;
  private int eventCount;
  private OffsetDateTime lastEventAt;

  public InteractionSummaryResponse(UUID id, Channel channel, String recipient, String subject,
      OffsetDateTime createdAt, int eventCount, OffsetDateTime lastEventAt) {
    this.id = id;
    this.channel = channel;
    this.recipient = recipient;
    this.subject = subject;
    this.createdAt = createdAt;
    this.eventCount = eventCount;
    this.lastEventAt = lastEventAt;
  }

  public UUID getId() {
    return id;
  }

  public Channel getChannel() {
    return channel;
  }

  public String getRecipient() {
    return recipient;
  }

  public String getSubject() {
    return subject;
  }

  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public int getEventCount() {
    return eventCount;
  }

  public OffsetDateTime getLastEventAt() {
    return lastEventAt;
  }
}
