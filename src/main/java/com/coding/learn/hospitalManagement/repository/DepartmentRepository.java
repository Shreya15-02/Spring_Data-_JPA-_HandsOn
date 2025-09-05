package com.coding.learn.hospitalManagement.repository;

import com.coding.learn.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
