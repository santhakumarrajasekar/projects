package com.example.tracker.service.impl;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.tracker.dto.InteractionDetailResponse;
import com.example.tracker.dto.InteractionSummaryResponse;
import com.example.tracker.model.MessageRecord;
import com.example.tracker.model.TrackingEvent;
import com.example.tracker.repository.MessageRecordRepository;
import com.example.tracker.repository.TrackingEventRepository;
import com.example.tracker.service.InteractionService;

@Service
public class InteractionServiceImpl implements InteractionService {

  private final MessageRecordRepository messageRecordRepository;
  private final TrackingEventRepository trackingEventRepository;

  public InteractionServiceImpl(MessageRecordRepository messageRecordRepository,
      TrackingEventRepository trackingEventRepository) {
    this.messageRecordRepository = messageRecordRepository;
    this.trackingEventRepository = trackingEventRepository;
  }

  @Override
  public List<InteractionSummaryResponse> listInteractions() {
    return messageRecordRepository.findAll().stream()
        .map(this::toSummary)
        .sorted(Comparator.comparing(InteractionSummaryResponse::getCreatedAt).reversed())
        .toList();
  }

  @Override
  public InteractionDetailResponse getInteraction(UUID messageId) {
    MessageRecord record = messageRecordRepository.findById(messageId)
        .orElseThrow(() -> new IllegalArgumentException("Message not found"));
    List<TrackingEvent> events = trackingEventRepository.findByMessageId(messageId);
    return new InteractionDetailResponse(
        record.getId(),
        record.getChannel(),
        record.getRecipient(),
        record.getSubject(),
        record.getBody(),
        record.getMediaUrl(),
        record.getTargetUrl(),
        record.getTranscript(),
        record.getSummary(),
        record.getDurationSeconds(),
        record.getMetadataJson(),
        record.getCreatedAt(),
        events
    );
  }

  private InteractionSummaryResponse toSummary(MessageRecord record) {
    List<TrackingEvent> events = trackingEventRepository.findByMessageId(record.getId());
    TrackingEvent lastEvent = events.stream()
        .max(Comparator.comparing(TrackingEvent::getCreatedAt))
        .orElse(null);
    return new InteractionSummaryResponse(
        record.getId(),
        record.getChannel(),
        record.getRecipient(),
        record.getSubject(),
        record.getCreatedAt(),
        events.size(),
        lastEvent == null ? null : lastEvent.getCreatedAt()
    );
  }
}
