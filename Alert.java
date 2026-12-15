package com.example.keka.dtos;

import com.example.keka.enums.Severity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Alert {
    private String serviceId;
    private Severity severity;
    private String title;
    private String dedupKey;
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
