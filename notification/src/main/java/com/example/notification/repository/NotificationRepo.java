package com.example.notification.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.notification.model.Notification;

@Repository
public interface NotificationRepo extends JpaRepository<Notification,Long> {

	List<Notification> findByPatientId(UUID patientId);

	List<Notification> findByIsRead(boolean isRead);

}
