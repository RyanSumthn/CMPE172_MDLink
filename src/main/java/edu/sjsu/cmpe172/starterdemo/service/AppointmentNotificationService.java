package edu.sjsu.cmpe172.starterdemo.service;

import edu.sjsu.cmpe172.starterdemo.integration.NotificationGateway;
import edu.sjsu.cmpe172.starterdemo.model.AppointmentNotificationContext;
import edu.sjsu.cmpe172.starterdemo.model.NotificationRequest;
import edu.sjsu.cmpe172.starterdemo.model.NotificationResponse;
import edu.sjsu.cmpe172.starterdemo.repository.AppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AppointmentNotificationService {
    private static final Logger log = LoggerFactory.getLogger(AppointmentNotificationService.class);

    private final AppointmentRepository appointmentRepository;
    private final NotificationGateway notificationGateway;

    public AppointmentNotificationService(AppointmentRepository appointmentRepository,
                                          NotificationGateway notificationGateway) {
        this.appointmentRepository = appointmentRepository;
        this.notificationGateway = notificationGateway;
    }

    public NotificationResponse sendConfirmation(long appointmentId) {
        log.info("Preparing notification request for appointmentId={}", appointmentId);

        AppointmentNotificationContext context = appointmentRepository.findNotificationContext(appointmentId);
        NotificationRequest request = new NotificationRequest(
                context.appointmentId(),
                context.patientEmail(),
                context.patientName(),
                context.providerName(),
                context.serviceName(),
                context.slotStartTime(),
                context.slotEndTime(),
                "APPOINTMENT_CONFIRMATION"
        );

        NotificationResponse response = notificationGateway.sendAppointmentConfirmation(request);
        log.info("Notification gateway returned status={} for appointmentId={}",
                response != null ? response.status() : "NULL", appointmentId);

        return response;
    }
}