package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired
	private EntityManager entityManager;

	@PostMapping("/employee")
	@Transactional
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
		 Employee saved = employeeRepository.save(employee);
		  employeeRepository.flush(); 
		  entityManager.refresh(saved); 
		    return employeeRepository.findById(saved.getEmployeeId())
		                             .map(ResponseEntity::ok)
		                             .orElse(ResponseEntity.notFound().build());
		 
	}

	@GetMapping("/employee")
	public ResponseEntity<List<Employee>> getAllEmployee() {
		List<Employee> save = employeeRepository.findAll();
		return new ResponseEntity<List<Employee>>(save, HttpStatus.OK);
	}

	@PutMapping("/employee/{id}")
	public ResponseEntity<Employee> getAllEmployee(@PathVariable("id") Long employeeID, @RequestBody Employee employee) {
		Employee save = employeeRepository.findById(employeeID).get();
		save.setEmployeeAddress(employee.getEmployeeAddress());
		save.setEmployeeName(employee.getEmployeeName());
		Employee save2 = employeeRepository.save(save);
		return new ResponseEntity<Employee>(save2, HttpStatus.OK);
	}
}
