package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.model.NotificationResponse;
import edu.sjsu.cmpe172.starterdemo.service.AppointmentNotificationService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appointments")
public class NotificationController {
    private final AppointmentNotificationService appointmentNotificationService;

    public NotificationController(AppointmentNotificationService appointmentNotificationService) {
        this.appointmentNotificationService = appointmentNotificationService;
    }

    @PostMapping("/{appointmentId}/notifications/confirmation")
    public NotificationResponse sendConfirmation(@PathVariable long appointmentId) {
        return appointmentNotificationService.sendConfirmation(appointmentId);
    }
}
