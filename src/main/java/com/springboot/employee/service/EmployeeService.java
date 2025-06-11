package com.springboot.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.employee.entity.EmployeesEntity;
import com.springboot.employee.repository.EmployeeRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {
	
	
	@Autowired
	private EmployeeRepository employeeRepository;

	public EmployeesEntity insertEmployee(EmployeesEntity emp) {
		return employeeRepository.save(emp);
	}
	
	public List<EmployeesEntity> getAllEmployees(){
		return employeeRepository.findAll();
	}
	
	public void deleteEmployee(Long id) {
		if(!employeeRepository.existsById(id)) {
			throw new EntityNotFoundException("Employee with ID " + id + " not found");
		}
		
		employeeRepository.deleteById(id);
	}
	
	public EmployeesEntity getEmployeeById(Long id) {
		return employeeRepository.findById(id).orElse(null);
	}
	
	public EmployeesEntity updateEmployee(Long id, EmployeesEntity emp) {
		Optional<EmployeesEntity> entity = employeeRepository.findById(id);
		
		if(entity.isPresent()) {
			EmployeesEntity employee = entity.get();
			
			employee.setName(emp.getName());
			employee.setEmail(emp.getEmail());
			employee.setDesignation(emp.getDesignation());
			employee.setAddress(emp.getAddress());
			
			return employeeRepository.save(employee);
		}else {
			return null;
		}
	}
}
