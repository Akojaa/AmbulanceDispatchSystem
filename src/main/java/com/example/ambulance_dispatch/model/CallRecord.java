/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ambulance_dispatch.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
/**
 *
 * @author akuecyel
 */

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CallRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String callerName;
    private String callerPhone;
    private String incidentLocation;
    private String incidentType;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(length = 1000)
    private String notes;

    private LocalDateTime lastUpdate;

    public enum Status {
        PENDING,
        ASSIGNED
    }
}