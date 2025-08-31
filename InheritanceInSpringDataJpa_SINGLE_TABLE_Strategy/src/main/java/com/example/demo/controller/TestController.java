package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.entity.Student;
import com.example.demo.repository.BaseRepository;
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
		Employee employee2 = Employee.builder().userName(employee.getUserName())
				.userAdharCard(employee.getUserAdharCard()).userEmail(employee.getUserEmail())
				.empDepartment(employee.getEmpDepartment()).build();

		Employee employee3 = employeeRepository.save(employee2);

		return new ResponseEntity<>(employee3, HttpStatus.OK);
	}

	@GetMapping("/employee")
	public ResponseEntity<List<Employee>> getAllEmployee(String dept) {

		List<Employee> byEmpDepartment = employeeRepository.findByEmpDepartment(dept);
		return new ResponseEntity<>(byEmpDepartment, HttpStatus.OK);
	}

	@PostMapping("/student")
	public ResponseEntity<Student> saveStudent(@RequestBody Student student) {

		Student student2 = Student.builder().userAdharCard(student.getUserAdharCard()).userEmail(student.getUserEmail())
				.userName(student.getUserName()).studentSchoolName(student.getStudentSchoolName()).build();
		Student save = studentRepository.save(student2);
		return new ResponseEntity<>(save, HttpStatus.OK);
	}

}
