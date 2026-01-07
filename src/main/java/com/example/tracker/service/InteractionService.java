package com.example.tracker.service;

import java.util.List;
import java.util.UUID;

import com.example.tracker.dto.InteractionDetailResponse;
import com.example.tracker.dto.InteractionSummaryResponse;

public interface InteractionService {

  List<InteractionSummaryResponse> listInteractions();

  InteractionDetailResponse getInteraction(UUID messageId);
}
