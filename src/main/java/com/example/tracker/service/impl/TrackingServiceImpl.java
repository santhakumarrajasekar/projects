package com.example.tracker.service.impl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.tracker.model.EventType;
import com.example.tracker.model.MessageRecord;
import com.example.tracker.model.TrackingEvent;
import com.example.tracker.repository.MessageRecordRepository;
import com.example.tracker.repository.TrackingEventRepository;
import com.example.tracker.service.TrackingService;

@Service
public class TrackingServiceImpl implements TrackingService {

  private final MessageRecordRepository messageRecordRepository;
  private final TrackingEventRepository trackingEventRepository;

  public TrackingServiceImpl(MessageRecordRepository messageRecordRepository,
      TrackingEventRepository trackingEventRepository) {
    this.messageRecordRepository = messageRecordRepository;
    this.trackingEventRepository = trackingEventRepository;
  }

  @Override
  public TrackingEvent recordEvent(UUID messageId, EventType eventType, String userAgent, String ipAddress) {
    TrackingEvent event = new TrackingEvent();
    event.setMessageId(messageId);
    event.setEventType(eventType);
    event.setUserAgent(userAgent);
    event.setIpAddress(ipAddress);
    event.setCreatedAt(OffsetDateTime.now());
    return trackingEventRepository.save(event);
  }

  @Override
  public Optional<MessageRecord> findMessage(UUID messageId) {
    return messageRecordRepository.findById(messageId);
  }

  @Override
  public List<TrackingEvent> findEvents(UUID messageId) {
    return trackingEventRepository.findByMessageId(messageId);
  }
}
