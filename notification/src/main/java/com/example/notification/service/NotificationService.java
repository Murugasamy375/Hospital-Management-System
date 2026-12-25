package com.example.notification.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.notification.dto.NotifyRequestDto;
import com.example.notification.dto.NotifyResponseDto;
import com.example.notification.mapper.NotificationMapper;
import com.example.notification.model.Notification;
import com.example.notification.repository.NotificationRepo;

@Service
public class NotificationService {
	
	@Autowired
	NotificationRepo notifiRepo;
	
	public List<NotifyResponseDto> getNotis() {
		List<Notification>nots=notifiRepo.findAll();
		List<NotifyResponseDto>patientResponseDto=nots.stream()
				.map(NotificationMapper::toDto).toList();	
						return patientResponseDto;
	}
	
	public NotifyResponseDto getNoti(Long id) {
		Notification nt=notifiRepo.findById(id).orElseThrow(null);
		return NotificationMapper.toDto(nt);
	}
	
	public NotifyResponseDto createNoti(NotifyRequestDto dto) {

	    Notification nt = NotificationMapper.toEntity(dto);

	    nt.setRead(false);
	    nt.setCreated_at(LocalDate.now());

	    Notification saved = notifiRepo.save(nt);

	    return NotificationMapper.toDto(saved);
	}
	public NotifyResponseDto updateNoti(NotifyRequestDto dto, Long id) {

	    Notification nt = notifiRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Notification not found"));

	    
	    nt.setMessage(dto.getMessage());

	    Notification updated = notifiRepo.save(nt);

	    return NotificationMapper.toDto(updated);
	}
	public List<NotifyResponseDto> getPatientNotis(UUID patientId) {

	    List<Notification> nots = notifiRepo.findByPatientId(patientId);

	    return nots.stream()
	            .map(NotificationMapper::toDto)
	            .toList();
	}
	public List<NotifyResponseDto> getNotifications(boolean isRead) {

	    return notifiRepo.findByIsRead(isRead)
	            .stream()
	            .map(NotificationMapper::toDto)
	            .toList();
	}
	public NotifyResponseDto markAsRead(Long id) {

	    Notification nt = notifiRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Notification not found"));

	    nt.setRead(true);

	    return NotificationMapper.toDto(notifiRepo.save(nt));
	}

	// Delete notification
	public void deleteNoti(Long id) {

	    Notification nt = notifiRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Notification not found"));

	    notifiRepo.delete(nt);
	}
	public void createFromBillingEvent(UUID patientId, String message) {

	    Notification nt = new Notification();

	    nt.setPatientId(patientId);
	    nt.setMessage(message);
	    nt.setRead(false);
	    nt.setCreated_at(LocalDate.now());

	    notifiRepo.save(nt);
	}
	
}
