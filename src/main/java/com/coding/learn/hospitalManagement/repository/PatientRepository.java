package com.coding.learn.hospitalManagement.repository;



import com.coding.learn.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.coding.learn.hospitalManagement.entity.Patient;
import com.coding.learn.hospitalManagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import lombok.ToString;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findByName(String name);  // JPA Query Method
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate , String email);
    List<Patient>  findByBirthDateBetween(LocalDate startDate, LocalDate endDate);
    List<Patient>  findByNameContainingOrderByIdDesc(String Query);

    @Query("select p from Patient p where p.bloodGroup = ?1")  //JPQL
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("select p from Patient p where p.birthDate >= :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

    @Query("select new com.coding.learn.hospitalManagement.dto.BloodGroupCountResponseEntity (p.bloodGroup, Count(p) )from Patient p group by p.bloodGroup ")
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();
    //List<Object[]> countEachByBloodGroupType();

    @Query(value = "select * from patient" , nativeQuery = true)  //Native Query -> JPQL doesn't require it to ask hibernate to convert it to SQL
    Page<Patient> findAllPatients(Pageable pageable);

    @Modifying// update the database
    @Transactional
    @Query("update Patient p set p.name = :name where p.id = :id")
    int updateNameById(@Param("name") String name , @Param("id") Long id);


    @Query("select p from Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    List<Patient> findAllPatientWithAppointment();

}
