package com.example.notification.mapper;

import com.example.notification.dto.NotifyRequestDto;
import com.example.notification.dto.NotifyResponseDto;
import com.example.notification.model.Notification;

public class NotificationMapper {
	
	public static NotifyResponseDto toDto(Notification notify) {
		NotifyResponseDto notiDto=new NotifyResponseDto();
		notiDto.setId(notify.getId());
		notiDto.setMessage(notify.getMessage());
		notiDto.setCreated_at(notify.getCreated_at());
		notiDto.setPatientId(notify.getPatientId());
		notiDto.setRead(notify.isRead());
		return notiDto;
	}
	public static Notification toEntity(NotifyRequestDto notify) {
		Notification notiDto=new Notification();
		notiDto.setId(notify.getId());
		notiDto.setMessage(notify.getMessage());
		notiDto.setPatientId(notify.getPatientId());
		
		return notiDto;
	}
}
