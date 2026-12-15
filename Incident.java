package com.example.keka.dtos;

import com.example.keka.enums.IncidentStatus;
import com.example.keka.enums.NotificationStatus;
import com.example.keka.enums.Severity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Incident {
    private String incidentId;
    private String serviceId;
    private Severity severity;
    private IncidentStatus status;
    private NotificationStatus notificationStatus;
}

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
