package com.example.PatientManage.mapper;

import java.time.LocalDate;

import com.example.PatientManage.dto.PatientRequestDto;
import com.example.PatientManage.dto.PatientResponseDto;
import com.example.PatientManage.model.Patient;

public class PatientMapper {
  public static PatientResponseDto toDto(Patient patient) {
	  PatientResponseDto patientDto=new PatientResponseDto();
	  patientDto.setId(patient.getId().toString());
	  patientDto.setName(patient.getName());
	  patientDto.setAddress(patient.getAddress());
	  patientDto.setEmail(patient.getEmail());
	  patientDto.setDateOfBirth(patient.getDateOfBirth().toString());
	  
	  return patientDto;
	  
  }
  public static Patient toPatient(PatientRequestDto patientDto) {
	  Patient patient =new Patient();
	  patient.setName(patientDto.getName());
	  patient.setAddress(patientDto.getAddress());
	  patient.setEmail(patientDto.getEmail());
	  patient.setDateOfBirth(LocalDate.parse(patientDto.getDate()));
	  patient.setRegisteredDate(LocalDate.parse(patientDto.getRegisteredDate()));
	  return patient;
	  
  }
}
