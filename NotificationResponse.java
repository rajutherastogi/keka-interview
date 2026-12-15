package com.example.keka.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class NotificationResponse {
    private String callSid;
    private String status;
    private String error;
    private String errorMesage;
}

/**
 * 200  { "callSid": "CA-7781", "status": "queued" }
 *
 * 4xx  { "error": "invalid_number", "message": "..." }
 *
 *       The request itself is bad. Retrying will not help.
 *
 * 5xx  { "error": "provider_unavailable", "message": "..." }
 *
 *       Transient.
 */
