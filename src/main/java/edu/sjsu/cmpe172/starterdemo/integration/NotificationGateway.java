package edu.sjsu.cmpe172.starterdemo.integration;

import edu.sjsu.cmpe172.starterdemo.model.NotificationRequest;
import edu.sjsu.cmpe172.starterdemo.model.NotificationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class NotificationGateway {
    private static final Logger log = LoggerFactory.getLogger(NotificationGateway.class);

    private final RestTemplate restTemplate;
    private final String notificationUrl;

    public NotificationGateway(RestTemplate restTemplate,
                               @Value("${mock.notification.url}") String notificationUrl) {
        this.restTemplate = restTemplate;
        this.notificationUrl = notificationUrl;
    }

    public NotificationResponse sendAppointmentConfirmation(NotificationRequest request) {
        log.info("Sending notification request to external service for appointmentId={}", request.appointmentId());

        try {
            ResponseEntity<NotificationResponse> response =
                    restTemplate.postForEntity(notificationUrl, request, NotificationResponse.class);

            log.info("External notification service responded with HTTP status={} for appointmentId={}",
                    response.getStatusCode(), request.appointmentId());

            return response.getBody();
        } catch (Exception e) {
            log.error("External notification request failed for appointmentId={}", request.appointmentId(), e);
            throw e;
        }
    }
}