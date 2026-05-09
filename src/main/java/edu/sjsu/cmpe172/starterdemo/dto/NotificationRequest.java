package edu.sjsu.cmpe172.starterdemo.dto;

public class NotificationRequest {
    private long appointmentId;
    private String patientEmail;
    private String providerName;
    private String serviceName;
    private String slotTime;

    public NotificationRequest() {
    }

    public NotificationRequest(long appointmentId, String patientEmail, String providerName, String serviceName, String slotTime) {
        this.appointmentId = appointmentId;
        this.patientEmail = patientEmail;
        this.providerName = providerName;
        this.serviceName = serviceName;
        this.slotTime = slotTime;
    }

    public long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientEmail() {
        return patientEmail;
    }

    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getSlotTime() {
        return slotTime;
    }

    public void setSlotTime(String slotTime) {
        this.slotTime = slotTime;
    }
}