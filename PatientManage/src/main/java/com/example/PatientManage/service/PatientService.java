package com.example.PatientManage.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.PatientManage.dto.PatientRequestDto;
import com.example.PatientManage.dto.PatientResponseDto;
import com.example.PatientManage.kafka.PatientProducer;
import com.example.PatientManage.mapper.PatientMapper;
import com.example.PatientManage.model.Patient;
import com.example.PatientManage.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepo;
    private final PatientProducer patientProducer;

    public PatientService(
            PatientRepository patientRepo,
            PatientProducer patientProducer) {

        this.patientRepo = patientRepo;
        this.patientProducer = patientProducer;
    }

    public List<PatientResponseDto> getPatients() {

        List<Patient> patients = patientRepo.findAll();

        return patients.stream()
                .map(PatientMapper::toDto)
                .toList();
    }

    public PatientResponseDto createPatient(
            PatientRequestDto patientRequestDto) {

        Patient newPatient = PatientMapper.toPatient(patientRequestDto);

        Patient savedPatient = patientRepo.save(newPatient);

        // Publish event after saving the patient
        patientProducer.publishPatientCreated(savedPatient);

        return PatientMapper.toDto(savedPatient);
    }

    public PatientResponseDto UpdatePatient(
            UUID id, PatientRequestDto patientRequestDto) {

        Patient patient = patientRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found with id: " + id));

        patient.setAddress(patientRequestDto.getAddress());
        patient.setName(patientRequestDto.getName());
        patient.setDateOfBirth(
                LocalDate.parse(patientRequestDto.getDate()));
        patient.setEmail(patientRequestDto.getEmail());

        Patient updatedPatient = patientRepo.save(patient);

        return PatientMapper.toDto(updatedPatient);
    }

    public PatientResponseDto getById(UUID id) {

        Patient patient = patientRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found with id: " + id));

        return PatientMapper.toDto(patient);
    }

    public PatientResponseDto deletePatient(UUID id) {

        Patient patient = patientRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found with id: " + id));

        patientRepo.deleteById(id);

        return PatientMapper.toDto(patient);
    }

    public List<PatientResponseDto> getPatientsByIds(
            List<UUID> patientIds) {

        List<Patient> patients = patientRepo.findAllById(patientIds);

        return patients.stream()
                .map(PatientMapper::toDto)
                .toList();
    }
}