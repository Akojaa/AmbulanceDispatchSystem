/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ambulance_dispatch.service;

import com.example.ambulance_dispatch.model.CallRecord;
import com.example.ambulance_dispatch.repository.CallRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
/**
 *
 * @author akuecyel
 */
@Service
@RequiredArgsConstructor
public class CallRecordService {

    private final CallRecordRepository callRecordRepository;

    public CallRecord saveCall(CallRecord call) {
        call.setLastUpdate(LocalDateTime.now());
        return callRecordRepository.save(call);
    }

    public CallRecord updateCall(Long id, String notes, CallRecord.Status status) {
        CallRecord existing = callRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Call not found"));
        existing.setNotes(notes);
        existing.setStatus(status);
        existing.setLastUpdate(LocalDateTime.now());
        return callRecordRepository.save(existing);
    }

    public List<CallRecord> getAllCalls() {
        return callRecordRepository.findAll();
    }
}
