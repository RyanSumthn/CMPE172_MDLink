package edu.sjsu.cmpe172.starterdemo.service;

import edu.sjsu.cmpe172.starterdemo.model.NotificationResponse;
import edu.sjsu.cmpe172.starterdemo.repository.AppointmentRepository;
import edu.sjsu.cmpe172.starterdemo.repository.SlotRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {
    private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);

    private final SlotRepository slotRepo;
    private final AppointmentRepository apptRepo;
    private final AppointmentNotificationService appointmentNotificationService;
    private final SystemMetricsService metricsService;

    public AppointmentService(SlotRepository slotRepo,
                              AppointmentRepository apptRepo,
                              AppointmentNotificationService appointmentNotificationService,
                              SystemMetricsService metricsService) {
        this.slotRepo = slotRepo;
        this.apptRepo = apptRepo;
        this.appointmentNotificationService = appointmentNotificationService;
        this.metricsService = metricsService;
    }

    @Transactional
    public long book(long userId, long slotId, long serviceId) {
        long start = System.currentTimeMillis();
        log.info("Booking attempt received: userId={}, slotId={}, serviceId={}", userId, slotId, serviceId);

        try {
            int updated = slotRepo.markSlotBookedIfAvailable(slotId);
            if (updated != 1) {
                long latency = System.currentTimeMillis() - start;
                metricsService.recordBookingFailure(latency);
                log.warn("Booking conflict: slotId={} was no longer available for userId={}", slotId, userId);
                throw new SlotAlreadyBookedException("Slot no longer available");
            }

            long appointmentId = apptRepo.createAppointment(userId, slotId, serviceId);

            NotificationResponse response = appointmentNotificationService.sendConfirmation(appointmentId);
            if (response == null || !"SENT".equalsIgnoreCase(response.status())) {
                long latency = System.currentTimeMillis() - start;
                metricsService.recordBookingFailure(latency);
                log.error("Notification service failed for appointmentId={}", appointmentId);
                throw new RuntimeException("Notification service failed");
            }

            long latency = System.currentTimeMillis() - start;
            metricsService.recordBookingSuccess(latency);
            log.info("Booking completed successfully: appointmentId={}, latencyMs={}", appointmentId, latency);

            return appointmentId;
        } catch (RuntimeException e) {
            if (!(e instanceof SlotAlreadyBookedException)) {
                long latency = System.currentTimeMillis() - start;
                metricsService.recordBookingFailure(latency);
                log.error("Unexpected booking failure: userId={}, slotId={}, serviceId={}",
                        userId, slotId, serviceId, e);
            }
            throw e;
        }
    }
}