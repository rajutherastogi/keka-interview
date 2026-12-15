package com.example.keka.service;

import com.example.keka.dtos.Alert;
import com.example.keka.dtos.Incident;
import com.example.keka.dtos.NotificationResponse;
import com.example.keka.enums.IncidentStatus;
import com.example.keka.enums.NotificationStatus;
import com.example.keka.enums.Severity;
import org.springframework.stereotype.Service;

import java.util.UUID;

// TODO - Refactor to Interface
@Service
public class NotificationService {
    private final MockService mockService;

    public NotificationService(MockService mockService) {
        this.mockService = mockService;
    }

    public Incident createIncident(Alert alert){
        if(alert.getSeverity() == Severity.CRITICAL){
            Incident incident = toIncident(alert);
            NotificationResponse notificationResponse = mockService.sendNotification();
            if(notificationResponse.getError() == null){
                incident.setStatus(IncidentStatus.NOTIFIED);
                incident.setNotificationStatus(NotificationStatus.SENT);
            }
            return incident;
        }
        return toIncident(alert);
    }

    private Incident toIncident(Alert alert){
        return Incident.builder()
                .incidentId(UUID.randomUUID().toString())
                .serviceId(alert.getServiceId())
                .severity(alert.getSeverity())
                .notificationStatus(NotificationStatus.SKIPPED)
                .build();
    }
}

/**
 * {
 *
 * "serviceId":  "svc-payments",
 *
 * "severity":   "CRITICAL",              // INFO | WARNING | CRITICAL
 *
 * "title":      "Payment gateway timeout",
 *
 * "dedupKey":   "payments-latency-001"
 *
 * }
 */

/**
 * {
 *
 * "incidentId":         "inc-1029",
 *
 * "serviceId":          "svc-payments",
 *
 * "severity":          "CRITICAL",
 *
 * "status":             "NOTIFIED",     // TRIGGERED | NOTIFIED
 *
 * "notificationStatus": "SENT"          // SENT | FAILED | SKIPPED
 *
 * }
 */
