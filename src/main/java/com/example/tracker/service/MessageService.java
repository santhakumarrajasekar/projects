package com.example.tracker.service;

import com.example.tracker.dto.SendMessageRequest;
import com.example.tracker.dto.SendMessageResponse;

public interface MessageService {

  SendMessageResponse sendMessage(SendMessageRequest request);
}
