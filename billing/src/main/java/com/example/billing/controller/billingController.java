
package com.example.billing.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.billing.dto.BillingRequestDto;
import com.example.billing.dto.BillingResponseDto;
import com.example.billing.dto.BillingUpdateDto;
import com.example.billing.dto.UnpaidPatientsDto;
import com.example.billing.service.BillingService;

@RestController
@RequestMapping("/api/bills")
public class billingController {

    @Autowired
    BillingService billingService;

    // Get all bills
    @GetMapping
    public ResponseEntity<List<BillingResponseDto>> getAllBills() {
        return ResponseEntity.ok(billingService.getPatients());
    }

    // Create a bill
    @PostMapping
    public ResponseEntity<BillingResponseDto> createBill(
            @RequestBody BillingRequestDto bill) {

        return ResponseEntity.ok(
                billingService.createBilling(bill));
    }

    // Update complete bill details
    @PutMapping("/{id}")
    public ResponseEntity<BillingResponseDto> updateBill(
            @RequestBody BillingUpdateDto updateDto,
            @PathVariable Long id) {

        return ResponseEntity.ok(
                billingService.UpdateBill(updateDto, id));
    }

    // Get bill by ID
    @GetMapping("/{id}")
    public ResponseEntity<BillingResponseDto> getBillById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                billingService.getById(id));
    }

    // Delete bill
    @DeleteMapping("/{id}")
    public ResponseEntity<BillingResponseDto> deleteBill(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                billingService.deleteBil(id));
    }

    // Update bill status
    @PatchMapping("/{id}/status")
    public ResponseEntity<BillingResponseDto> updateBillStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                billingService.UpdateBill(status, id));
    }

    // Get all bills for a particular patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<BillingResponseDto>> getPatientBills(
            @PathVariable UUID patientId) {

        return ResponseEntity.ok(
                billingService.getPatientBills(patientId));
    }

    // Get distinct patient IDs with unpaid bills
    @GetMapping("/unpaid/patient-ids")
    public ResponseEntity<List<UUID>> getUnpaidPatientIds() {

        return ResponseEntity.ok(
                billingService.getUnpaidPatientsIds());
    }

    // Get unpaid bills along with patient names
    @GetMapping("/unpaid/patients")
    public ResponseEntity<List<UnpaidPatientsDto>> getUnpaidPatients() {

        return ResponseEntity.ok(
                billingService.getUnpaidPatients());
    }
}
