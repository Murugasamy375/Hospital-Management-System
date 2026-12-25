
package com.example.analytics.service;

import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.example.analytics.dto.BillingEvent;
import com.example.analytics.dto.PatientEvent;

@Service
public class AnalyticsService {

    private final JdbcTemplate jdbcTemplate;

    public AnalyticsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Get total patient count
    public long getPatientCount() {

        String sql = """
                SELECT COUNT(*)
                FROM patient_view
                """;

        return jdbcTemplate.queryForObject(sql, Long.class);
    }


    // Get total billing count and unpaid count
    public Map<String, Long> getBillingCount() {

        String sql = """
                SELECT
                    COUNT(*) AS billings,
                    COUNT(CASE WHEN status = 'PENDING' THEN 1 END) AS unpaid
                FROM billing_view
                """;

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->

                Map.of(
                        "billings", rs.getLong("billings"),
                        "unpaid", rs.getLong("unpaid")
                )
        );
    }


    // Save patient information
    public void savePatient(PatientEvent patient) {

        String sql = """
                INSERT INTO patient_view (patient_id, name)
                VALUES (?, ?)
                ON DUPLICATE KEY UPDATE
                    name = VALUES(name)
                """;

        jdbcTemplate.update(
                sql,
                patient.getPatientId(),
                patient.getName()
        );
    }


    // Process billing events
    public void saveBilling(BillingEvent billing) {

        String eventType = billing.getEventType();

        if ("BILL_DELETED".equals(eventType)) {

            String sql = """
                    DELETE FROM billing_view
                    WHERE bill_id = ?
                    """;

            jdbcTemplate.update(sql, billing.getBillId());

            return;
        }

        if ("BILL_CREATED".equals(eventType)
                || "BILL_UPDATED".equals(eventType)
                || "BILL_PAID".equals(eventType)) {

            String sql = """
                    INSERT INTO billing_view
                    (bill_id, patient_id, amount, status, created_at)
                    VALUES (?, ?, ?, ?, ?)
                    ON DUPLICATE KEY UPDATE
                        patient_id = VALUES(patient_id),
                        amount = VALUES(amount),
                        status = VALUES(status),
                        created_at = VALUES(created_at)
                    """;

            jdbcTemplate.update(
                    sql,
                    billing.getBillId(),
                    billing.getPatientId().toString(),
                    billing.getAmount(),
                    billing.getStatus(),
                    billing.getCreatedAt()
            );

            return;
        }

        throw new IllegalArgumentException(
                "Unknown billing event type: " + eventType
        );
    }
}