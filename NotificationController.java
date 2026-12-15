package com.example.keka.controller;

import com.example.keka.dtos.Alert;
import com.example.keka.dtos.Incident;
import com.example.keka.service.NotificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alerts")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public Incident createIncident(@RequestBody Alert alert) {
        return notificationService.createIncident(alert);
    }
}

