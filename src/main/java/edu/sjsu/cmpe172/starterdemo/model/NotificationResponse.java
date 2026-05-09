package edu.sjsu.cmpe172.starterdemo.model;

public record NotificationResponse(
        String status,
        String externalReference,
        String message
) {}
