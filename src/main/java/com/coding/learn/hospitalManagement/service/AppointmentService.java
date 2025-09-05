package com.coding.learn.hospitalManagement.service;


import com.coding.learn.hospitalManagement.entity.Appointment;
import com.coding.learn.hospitalManagement.entity.Doctor;
import com.coding.learn.hospitalManagement.entity.Patient;
import com.coding.learn.hospitalManagement.repository.AppointmentRepository;
import com.coding.learn.hospitalManagement.repository.DoctorRepository;
import com.coding.learn.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository  patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        if(appointment.getId()!=null) throw new IllegalArgumentException("Appointment should not have id");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); // maintain  consistency

        return  appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();

        appointment.setDoctor(doctor);// appointment own rha toh save krne ki jaroorat nhi
        return appointment;
    }
}
