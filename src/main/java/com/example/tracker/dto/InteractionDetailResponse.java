package com.example.tracker.dto;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import com.example.tracker.model.Channel;
import com.example.tracker.model.TrackingEvent;

public class InteractionDetailResponse {

  private UUID id;
  private Channel channel;
  private String recipient;
  private String subject;
  private String body;
  private String mediaUrl;
  private String targetUrl;
  private String transcript;
  private String summary;
  private Integer durationSeconds;
  private String metadataJson;
  private OffsetDateTime createdAt;
  private List<TrackingEvent> events;

  public InteractionDetailResponse(UUID id, Channel channel, String recipient, String subject, String body,
      String mediaUrl, String targetUrl, String transcript, String summary, Integer durationSeconds,
      String metadataJson, OffsetDateTime createdAt, List<TrackingEvent> events) {
    this.id = id;
    this.channel = channel;
    this.recipient = recipient;
    this.subject = subject;
    this.body = body;
    this.mediaUrl = mediaUrl;
    this.targetUrl = targetUrl;
    this.transcript = transcript;
    this.summary = summary;
    this.durationSeconds = durationSeconds;
    this.metadataJson = metadataJson;
    this.createdAt = createdAt;
    this.events = events;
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

  public String getBody() {
    return body;
  }

  public String getMediaUrl() {
    return mediaUrl;
  }

  public String getTargetUrl() {
    return targetUrl;
  }

  public String getTranscript() {
    return transcript;
  }

  public String getSummary() {
    return summary;
  }

  public Integer getDurationSeconds() {
    return durationSeconds;
  }

  public String getMetadataJson() {
    return metadataJson;
  }

  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public List<TrackingEvent> getEvents() {
    return events;
  }
}
