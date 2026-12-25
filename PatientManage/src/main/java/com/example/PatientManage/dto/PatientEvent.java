package com.example.PatientManage.dto;

public class PatientEvent {

    private String eventType;
    private String patientId;
    private String name;

    public PatientEvent() {
    }

    public PatientEvent(String eventType, String patientId, String name) {
        this.eventType = eventType;
        this.patientId = patientId;
        this.name = name;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}