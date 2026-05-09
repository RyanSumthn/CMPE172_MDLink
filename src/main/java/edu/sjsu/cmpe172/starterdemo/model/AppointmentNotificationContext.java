package edu.sjsu.cmpe172.starterdemo.model;

public record AppointmentNotificationContext(
        long appointmentId,
        String patientEmail,
        String patientName,
        String providerName,
        String serviceName,
        String slotStartTime,
        String slotEndTime
) {
}