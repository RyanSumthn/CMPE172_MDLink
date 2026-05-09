package edu.sjsu.cmpe172.starterdemo.model;

public record HealthResponse(
        String status,
        String database,
        String notificationServiceConfig,
        long successfulBookings,
        long failedBookings,
        long averageBookingLatencyMs,
        String timestamp
) {
}