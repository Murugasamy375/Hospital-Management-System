package com.example.billing.Repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.billing.model.Billing;

@Repository
public interface BillingRepo extends JpaRepository<Billing,Long>{

	List<Billing> findByPatientId(UUID patientId);
    List<Billing> findAllByStatus(String status);
}
