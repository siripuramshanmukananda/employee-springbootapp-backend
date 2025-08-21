package com.springboot.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.employee.entity.EmployeesEntity;
import com.springboot.employee.service.EmployeeService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public EmployeesEntity insertEmployee(@RequestBody EmployeesEntity emp) {
		return employeeService.insertEmployee(emp);
	}
	
	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public List<EmployeesEntity> getAllEmployees(){
		return employeeService.getAllEmployees();
	}
	
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
		try {
			employeeService.deleteEmployee(id);
			return new ResponseEntity<>("Employee with ID " + id + " deleted succesfully", HttpStatus.OK);
		} catch (EntityNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<?> getEmployeeById(@PathVariable Long id){
		EmployeesEntity emp = employeeService.getEmployeeById(id);
		if(emp == null) {
			return ResponseEntity.notFound().build();
		}else {
			return ResponseEntity.ok(emp);
		}
	}
	
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody EmployeesEntity emp){
		EmployeesEntity updatedEntity = employeeService.updateEmployee(id, emp); 
		
		if(updatedEntity == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}else {
			return ResponseEntity.ok(updatedEntity);
		}
	}
	
	
}
