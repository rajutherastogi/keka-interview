package com.example.keka.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@AllArgsConstructor
@Data
public class NotificationRequest {
    private String receiverContact;
    private String message;
}
