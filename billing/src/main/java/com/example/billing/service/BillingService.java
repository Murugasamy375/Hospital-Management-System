package com.example.billing.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.billing.Repository.BillingRepo;
import com.example.billing.client.PatientClient;
import com.example.billing.dto.BillingRequestDto;
import com.example.billing.dto.BillingResponseDto;
import com.example.billing.dto.BillingUpdateDto;
import com.example.billing.dto.PatientResponseDto;
import com.example.billing.dto.UnpaidPatientsDto;
import com.example.billing.event.BillingEvent;
import com.example.billing.mapper.BillingMapper;
import com.example.billing.model.Billing;
import com.example.billing.producer.BillingProducer;

@Service
public class BillingService {

    @Autowired
    private BillingRepo billingRepo;

    @Autowired
    private PatientClient patientClient;

    @Autowired
    private BillingProducer billingProducer;


    // Get all bills
    public List<BillingResponseDto> getPatients() {

        List<Billing> billings = billingRepo.findAll();

        return billings.stream()
                .map(BillingMapper::toResponse)
                .toList();
    }


    // Create a bill
    public BillingResponseDto createBilling(BillingRequestDto bill) {

        Billing newBill = BillingMapper.toBill(bill);

        newBill.setCreatedAt(LocalDate.now());

        Billing savedBill = billingRepo.save(newBill);

        // Publish BILL_CREATED event
        BillingEvent event = new BillingEvent(
                "BILL_CREATED",
                savedBill.getId(),
                savedBill.getPatientId(),
                savedBill.getAmount(),
                savedBill.getStatus(),
                savedBill.getCreatedAt()
        );

        billingProducer.sendBillingEvent(event);

        return BillingMapper.toResponse(savedBill);
    }


    // Update amount and status
    public BillingResponseDto UpdateBill(BillingUpdateDto updateDto, Long id) {

        Billing bill = billingRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Bill not found with id: " + id));

        bill.setAmount(updateDto.getAmount());
        bill.setStatus(updateDto.getStatus());

        Billing updatedBill = billingRepo.save(bill);

        // Publish BILL_UPDATED event
        BillingEvent event = new BillingEvent(
                "BILL_UPDATED",
                updatedBill.getId(),
                updatedBill.getPatientId(),
                updatedBill.getAmount(),
                updatedBill.getStatus(),
                updatedBill.getCreatedAt()
        );

        billingProducer.sendBillingEvent(event);

        return BillingMapper.toResponse(updatedBill);
    }


    // Get bill by ID
    public BillingResponseDto getById(Long id) {

        Billing bill = billingRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Bill not found with id: " + id));

        return BillingMapper.toResponse(bill);
    }


    // Delete bill
    public BillingResponseDto deleteBil(Long id) {

        Billing bill = billingRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Bill not found with id: " + id));

        // Publish BILL_DELETED event
        BillingEvent event = new BillingEvent(
                "BILL_DELETED",
                bill.getId(),
                bill.getPatientId(),
                bill.getAmount(),
                bill.getStatus(),
                bill.getCreatedAt()
        );

        billingProducer.sendBillingEvent(event);

        billingRepo.deleteById(id);

        return BillingMapper.toResponse(bill);
    }


    // Update bill status
    public BillingResponseDto UpdateBill(String status, Long id) {

        Billing bill = billingRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Bill not found with id: " + id));

        bill.setStatus(status);

        Billing updatedBill = billingRepo.save(bill);

        // Publish the appropriate event
        String eventType = "PAID".equalsIgnoreCase(status)
                ? "BILL_PAID"
                : "BILL_UPDATED";

        BillingEvent event = new BillingEvent(
                eventType,
                updatedBill.getId(),
                updatedBill.getPatientId(),
                updatedBill.getAmount(),
                updatedBill.getStatus(),
                updatedBill.getCreatedAt()
        );

        billingProducer.sendBillingEvent(event);

        return BillingMapper.toResponse(updatedBill);
    }


    // Get all bills for a particular patient
    public List<BillingResponseDto> getPatientBills(UUID patient_id) {

        List<Billing> bills = billingRepo.findByPatientId(patient_id);

        return bills.stream()
                .map(BillingMapper::toResponse)
                .toList();
    }


    // Get unpaid patient IDs
    public List<UUID> getUnpaidPatientsIds() {

        List<Billing> bills = billingRepo.findAllByStatus("PENDING");

        return bills.stream()
                .map(Billing::getPatientId)
                .distinct()
                .toList();
    }


    // Get unpaid patients with their details
    public List<UnpaidPatientsDto> getUnpaidPatients() {

        List<Billing> bills = billingRepo.findAllByStatus("PENDING");

        List<UUID> patientIds = bills.stream()
                .map(Billing::getPatientId)
                .distinct()
                .toList();

        if (patientIds.isEmpty()) {
            return List.of();
        }

        List<PatientResponseDto> patients =
                patientClient.getPatients(patientIds);

        Map<UUID, String> patientMap = patients.stream()
                .collect(Collectors.toMap(
                        patient -> UUID.fromString(patient.getId()),
                        PatientResponseDto::getName
                ));

        return bills.stream().map(bill -> {

            UnpaidPatientsDto dto = new UnpaidPatientsDto();

            dto.setId(bill.getId());
            dto.setPatientId(bill.getPatientId());
            dto.setName(patientMap.get(bill.getPatientId()));
            dto.setAmt(bill.getAmount());
            dto.setStatus(bill.getStatus());

            return dto;

        }).toList();
    }
}