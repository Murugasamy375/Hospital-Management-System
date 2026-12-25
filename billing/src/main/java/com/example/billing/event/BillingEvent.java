package com.example.billing.event;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class BillingEvent {

    private String eventType;
    private Long billId;
    private UUID patientId;
    private BigDecimal amount;
    private String status;
    private LocalDate createdAt;

    public BillingEvent() {
    }

    public BillingEvent(String eventType, Long billId, UUID patientId,
                        BigDecimal amount, String status, LocalDate createdAt) {
        this.eventType = eventType;
        this.billId = billId;
        this.patientId = patientId;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public UUID getPatientId() {
        return patientId;
    }

    public void setPatientId(UUID patientId) {
        this.patientId = patientId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }
}
