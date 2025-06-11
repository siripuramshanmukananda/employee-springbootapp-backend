package com.springboot.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.employee.entity.EmployeesEntity;


@Repository
public interface EmployeeRepository extends JpaRepository<EmployeesEntity, Long>{

}
