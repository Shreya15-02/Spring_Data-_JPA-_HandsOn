package com.coding.learn.hospitalManagement;

import com.coding.learn.hospitalManagement.entity.Appointment;
import com.coding.learn.hospitalManagement.entity.Insurance;
import com.coding.learn.hospitalManagement.entity.Patient;
import com.coding.learn.hospitalManagement.service.AppointmentService;
import com.coding.learn.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;
    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

      Patient patient= insuranceService.assignInsuranceToPatient(insurance,1L);
        System.out.println(patient);

      var updatedPatient  = insuranceService.disassociateInsuranceFromPatient(patient.getId());
        System.out.println(updatedPatient);


    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,1,14,0))
                .reason("All Well")
                .build();

        var newAppointment =appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(newAppointment);

        var reassignedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(1L,2L);
        System.out.println(reassignedAppointment);
    }
}
