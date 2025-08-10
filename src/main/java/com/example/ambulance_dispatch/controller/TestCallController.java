/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ambulance_dispatch.controller;

import com.example.ambulance_dispatch.model.CallRecord;
import com.example.ambulance_dispatch.service.CallRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @author akuecyel
 */
@RestController
@RequestMapping("/calls")
@RequiredArgsConstructor
public class TestCallController {

    private final CallRecordService callRecordService;

    // Create a new call record
    @PostMapping
    public CallRecord createCall(@RequestBody CallRecord call) {
        call.setStatus(CallRecord.Status.PENDING); // default status
        return callRecordService.saveCall(call);
    }

    // Update an existing call
    @PutMapping("/{id}")
    public CallRecord updateCall(@PathVariable Long id,
                                 @RequestParam String notes,
                                 @RequestParam CallRecord.Status status) {
        return callRecordService.updateCall(id, notes, status);
    }

    // Get all calls
    @GetMapping
    public List<CallRecord> getAllCalls() {
        return callRecordService.getAllCalls();
    }
}
