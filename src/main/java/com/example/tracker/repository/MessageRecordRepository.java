package com.example.tracker.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tracker.model.MessageRecord;

public interface MessageRecordRepository extends JpaRepository<MessageRecord, UUID> {
}
