package edu.sjsu.cmpe172.starterdemo.model;

public record AvailabilitySlot(
        long slotId,
        String startTime,
        String endTime,
        String status,
        long providerId
) {}
