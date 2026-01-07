package com.example.tracker.service.impl;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.example.tracker.dto.SendMessageRequest;
import com.example.tracker.dto.SendMessageResponse;
import com.example.tracker.dto.TrackingSnippet;
import com.example.tracker.model.MessageRecord;
import com.example.tracker.repository.MessageRecordRepository;
import com.example.tracker.service.MessageService;
import com.example.tracker.service.TrackingLinkBuilder;

@Service
public class DefaultMessageService implements MessageService {

  private final MessageRecordRepository messageRecordRepository;
  private final TrackingLinkBuilder trackingLinkBuilder;
  private final ObjectMapper objectMapper;

  public DefaultMessageService(MessageRecordRepository messageRecordRepository,
      TrackingLinkBuilder trackingLinkBuilder,
      ObjectMapper objectMapper) {
    this.messageRecordRepository = messageRecordRepository;
    this.trackingLinkBuilder = trackingLinkBuilder;
    this.objectMapper = objectMapper;
  }

  @Override
  public SendMessageResponse sendMessage(SendMessageRequest request) {
    MessageRecord record = new MessageRecord();
    record.setId(UUID.randomUUID());
    record.setChannel(request.getChannel());
    record.setRecipient(request.getRecipient());
    record.setSubject(request.getSubject());
    record.setBody(request.getBody());
    record.setMediaUrl(request.getMediaUrl());
    record.setTargetUrl(request.getTargetUrl());
    record.setTranscript(request.getTranscript());
    record.setSummary(request.getSummary());
    record.setDurationSeconds(request.getDurationSeconds());
    record.setMetadataJson(writeMetadata(request));
    record.setCreatedAt(OffsetDateTime.now());
    messageRecordRepository.save(record);

    TrackingSnippet trackingSnippet = trackingLinkBuilder.build(record.getId(), record.getTargetUrl());
    return new SendMessageResponse(record.getId(), trackingSnippet);
  }

  private String writeMetadata(SendMessageRequest request) {
    if (request.getMetadata() == null || request.getMetadata().isEmpty()) {
      return null;
    }
    try {
      return objectMapper.writeValueAsString(request.getMetadata());
    } catch (JsonProcessingException exception) {
      throw new IllegalStateException("Unable to serialize metadata", exception);
    }
  }
}
