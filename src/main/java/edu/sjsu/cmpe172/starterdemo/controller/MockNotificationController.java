package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.model.NotificationRequest;
import edu.sjsu.cmpe172.starterdemo.model.NotificationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mock-external/notifications")
public class MockNotificationController {
    private static final Logger log = LoggerFactory.getLogger(MockNotificationController.class);

    @PostMapping("/appointment-confirmation")
    public NotificationResponse sendAppointmentConfirmation(@RequestBody NotificationRequest request) {
        log.info("Mock notification accepted for appointment {} to {}", request.appointmentId(), request.patientEmail());

        return new NotificationResponse(
                "SENT",
                "mock-notify-" + request.appointmentId(),
                "Confirmation prepared for " + request.patientEmail()
        );
    }
}