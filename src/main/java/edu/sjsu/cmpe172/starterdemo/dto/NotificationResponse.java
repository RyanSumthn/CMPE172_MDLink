package edu.sjsu.cmpe172.starterdemo.dto;

public class NotificationResponse {
    private String status;
    private String messageId;

    public NotificationResponse() {
    }

    public NotificationResponse(String status, String messageId) {
        this.status = status;
        this.messageId = messageId;
    }

    public String getStatus() {
        return status;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }
}