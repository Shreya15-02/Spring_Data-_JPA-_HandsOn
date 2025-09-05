package com.coding.learn.hospitalManagement.service;

import com.coding.learn.hospitalManagement.entity.Insurance;
import com.coding.learn.hospitalManagement.entity.Patient;
import com.coding.learn.hospitalManagement.repository.InsuranceRepository;
import com.coding.learn.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final
    PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).
                orElseThrow(()-> new EntityNotFoundException("Patient Not found"));

        patient.setInsurance(insurance); //bidirectional consistency maintenance

        return patient;
    }

    @Transactional
    public  Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).
                orElseThrow(()-> new EntityNotFoundException("Patient Not found"));

              patient.setInsurance(null);

              return patient;
    }
}
