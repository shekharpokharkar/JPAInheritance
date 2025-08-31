package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.entity.Student;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.StudentRepository;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class TestController {

	private StudentRepository studentRepository;
	private EmployeeRepository employeeRepository;

	@PostMapping("/employee")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
		Employee save = employeeRepository.save(employee);
		return new ResponseEntity<>(save, HttpStatus.OK);
	}

	@GetMapping("/employee")
	public ResponseEntity<List<Employee>> getAllEmployee() {
		return new ResponseEntity<>(employeeRepository.findAll(), HttpStatus.OK);
	}

	@PostMapping("/student")
	public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
		Student save = studentRepository.save(student);
		return new ResponseEntity<>(save, HttpStatus.OK);
	}

	@GetMapping("/student")
	public ResponseEntity<List<Student>> getAllStudent() {
		return new ResponseEntity<>(studentRepository.findAll(), HttpStatus.OK);
	}

}
