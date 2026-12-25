package com.example.PatientManage.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PatientManage.dto.PatientRequestDto;
import com.example.PatientManage.dto.PatientResponseDto;
import com.example.PatientManage.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/patients") 
public class PatientController {
	@Autowired
	PatientService patientService;
	
	
	@GetMapping()
	public ResponseEntity<List<PatientResponseDto>> getPatients(){
		List<PatientResponseDto>patients= patientService.getPatients();
		return ResponseEntity.ok().body(patients);
		
	}
	@PostMapping()
	public ResponseEntity<PatientResponseDto> createPatient(@Valid @RequestBody PatientRequestDto patient){
		PatientResponseDto patientResponseDto=patientService.createPatient(patient);
		return ResponseEntity.ok().body(patientResponseDto);
		
	}
	@PutMapping("{id}")
	public ResponseEntity<PatientResponseDto> updatePatient(@PathVariable UUID id,@RequestBody PatientRequestDto patientRequestDto){
		PatientResponseDto patientResponseDto = patientService.UpdatePatient(id, patientRequestDto);
		return ResponseEntity.ok().body(patientResponseDto);
	}
	@GetMapping("{id}")
	public ResponseEntity<PatientResponseDto> getById(@PathVariable UUID id){
		PatientResponseDto patientResponseDto=patientService.getById(id);
		return ResponseEntity.ok().body(patientResponseDto);
	}
	@DeleteMapping("{id}")
	public ResponseEntity<PatientResponseDto> deletePatient(@PathVariable UUID id){
		PatientResponseDto patientResponseDto=patientService.deletePatient(id);
		return ResponseEntity.ok().body(patientResponseDto);
		
	}
	@PostMapping("/bulk")
	public ResponseEntity<List<PatientResponseDto>> getPatientsByIds(
	        @RequestBody List<UUID> patientIds) {

	    List<PatientResponseDto> patients =
	            patientService.getPatientsByIds(patientIds);

	    return ResponseEntity.ok(patients);
	}
	
	
	
	
	
	
	
}
