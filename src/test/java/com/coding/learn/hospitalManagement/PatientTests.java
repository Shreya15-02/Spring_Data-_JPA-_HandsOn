package com.coding.learn.hospitalManagement;

import com.coding.learn.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.coding.learn.hospitalManagement.entity.Patient;
import com.coding.learn.hospitalManagement.entity.type.BloodGroupType;
import com.coding.learn.hospitalManagement.repository.PatientRepository;
import com.coding.learn.hospitalManagement.service.PatientService;
import lombok.ToString;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest

public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){

      List<Patient> patientList=  patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods(){
       // Patient patient=  patientService.getPatientById(1L);
      // System.out.println(patient);
        //Patient patient = patientRepository.findByName("Diva Patel");
        //List <Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1985,3,10), "emma@gmail.com");
        //List <Patient> patientList = patientRepository.findByBirthDateBetween(LocalDate.of(1992,11,25) , LocalDate.of(2000,7,8));
        // List <Patient> patientList = patientRepository.findByNameContainingOrderByIdDesc("Aa");
        //List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.B_NEGATIVE);
        //List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1992,11,25));
//         List<Object[]>  bloodGroupList = patientRepository.countEachByBloodGroupType();
//        for(Object[] obj : bloodGroupList){
//            System.out.println(obj[0] +" " + obj[1]);
//        }

//        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(0,2));
//        for(Patient patient : patientList){
//            System.out.println(patient);
//        }

//        int rowUpdated = patientRepository.updateNameById("Disha Gupta" ,2L);
//        System.out.println(rowUpdated);


//        List<BloodGroupCountResponseEntity>  bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponse : bloodGroupList){
//            System.out.println(bloodGroupCountResponse);
//       }

        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }
}
