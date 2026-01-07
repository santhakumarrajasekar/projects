package com.example.tracker.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.tracker.model.EventType;
import com.example.tracker.model.MessageRecord;
import com.example.tracker.model.TrackingEvent;

public interface TrackingService {

  TrackingEvent recordEvent(UUID messageId, EventType eventType, String userAgent, String ipAddress);

  Optional<MessageRecord> findMessage(UUID messageId);

  List<TrackingEvent> findEvents(UUID messageId);
}
