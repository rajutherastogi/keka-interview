package com.example.keka.service;

import com.example.keka.dtos.Incident;
import com.example.keka.dtos.NotificationResponse;
import org.springframework.stereotype.Component;

@Component
public class MockService {
    private static String CALL_SID = "CA-7781";
    private static String STATUS = "QUEUED";
    private static String INVALID_ERROR = "INVALID_REQUEST";
    private static String INVALID_ERROR_MESSAGE = "INVALID";
    private static String INTERNAL_ERROR = "INTERNAL_ERROR";
    private static String INTERNAL_ERROR_MESSAGE = "INTERNAL_ERROR";

    public NotificationResponse sendNotification(){
        return sendSuccessNotification();
    }
    public NotificationResponse sendSuccessNotification() {
        return NotificationResponse.builder()
                .callSid(CALL_SID)
                .status(STATUS)
                .build();

    }

    public NotificationResponse failNotificationWith4XX() {
        return NotificationResponse.builder()
                .error(INVALID_ERROR)
                .errorMesage(INVALID_ERROR_MESSAGE)
                .build();
    }

    public NotificationResponse failNotificationWith5XX() {
        return NotificationResponse.builder()
                .error(INTERNAL_ERROR)
                .errorMesage(INTERNAL_ERROR_MESSAGE)
                .build();
    }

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
