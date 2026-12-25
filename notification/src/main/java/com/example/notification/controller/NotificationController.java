package com.example.notification.controller;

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
import org.springframework.web.bind.annotation.RestController;

import com.example.notification.dto.NotifyRequestDto;
import com.example.notification.dto.NotifyResponseDto;
import com.example.notification.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    NotificationService notificationService;

    @GetMapping
    public ResponseEntity<List<NotifyResponseDto>> getNotis() {
        return ResponseEntity.ok(notificationService.getNotis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotifyResponseDto> getNoti(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.getNoti(id));
    }

    @PostMapping
    public ResponseEntity<NotifyResponseDto> createNoti(
            @RequestBody NotifyRequestDto dto) {
        return ResponseEntity.ok(notificationService.createNoti(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotifyResponseDto> updateNoti(
            @RequestBody NotifyRequestDto dto,
            @PathVariable Long id) {
        return ResponseEntity.ok(notificationService.updateNoti(dto, id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<NotifyResponseDto>> getPatientNotis(
            @PathVariable UUID patientId) {
        return ResponseEntity.ok(notificationService.getPatientNotis(patientId));
    }

    @GetMapping("/unread")
    public ResponseEntity<List<NotifyResponseDto>> getUnreadNotis() {
        return ResponseEntity.ok(notificationService.getNotifications(false));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<NotifyResponseDto> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNoti(@PathVariable Long id) {
        notificationService.deleteNoti(id);
        return ResponseEntity.noContent().build();
    }
}

