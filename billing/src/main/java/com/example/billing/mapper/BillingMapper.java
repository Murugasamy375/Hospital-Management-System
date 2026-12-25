package com.example.billing.mapper;

import com.example.billing.dto.BillingRequestDto;
import com.example.billing.dto.BillingResponseDto;
import com.example.billing.model.Billing;

public class BillingMapper {
	public static BillingResponseDto toResponse(Billing bill) {
		BillingResponseDto billingResponseDto=new BillingResponseDto();
		billingResponseDto.setId(bill.getId());
		billingResponseDto.setAmount(bill.getAmount());
		billingResponseDto.setCreatedAt(bill.getCreatedAt());
		billingResponseDto.setPatientId(bill.getPatientId());
		billingResponseDto.setStatus(bill.getStatus());
		return billingResponseDto;
				
	}
	public static Billing toBill(BillingRequestDto bill) {
		Billing billingResponseDto=new Billing();
		billingResponseDto.setAmount(bill.getAmount());
		billingResponseDto.setCreatedAt(bill.getCreatedAt());
		billingResponseDto.setPatientId(bill.getPatientId());
		billingResponseDto.setStatus(bill.getStatus());
		return billingResponseDto;
				 
	}
//	public static BillingResponseDto updateBill(BillingUpdateDto bill,Billing curr_pro) {
//		BillingResponseDto billingResponseDto=new BillingResponseDto();
//		billingResponseDto.setAmount(bill.getAmount());
//		billingResponseDto.setStatus(bill.getStatus());
//		billingResponseDto.setId(curr_pro.getId());
//		billingResponseDto.setCreatedAt(curr_pro.getCreatedAt());
//		billingResponseDto.setPatientId(curr_pro.getPatientId());
//		return billingResponseDto;
//	}
}
