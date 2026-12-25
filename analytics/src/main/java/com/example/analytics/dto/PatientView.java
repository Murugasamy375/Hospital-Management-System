package com.example.analytics.dto;


public class PatientView {

    private String patientId;
    private String name;
    private String status;

    public PatientView(String patientId, String name, String status) {
        this.patientId = patientId;
        this.name = name;
        this.status = status;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}
