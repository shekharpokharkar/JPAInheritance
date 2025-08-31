package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@RestController

public class TestController {

	public TestController() {
		super();
		System.out.println("****************");
	}

	@Autowired
	private StudentRepository studentRepository;

	@PostMapping("/student")
	public ResponseEntity<Student> saveStudent(@RequestBody Student student) {

		Student save = studentRepository.save(student);
		return new ResponseEntity<Student>(save, HttpStatus.OK);

	}

	
	@GetMapping("/student")
	public ResponseEntity<List<Student>> getAllStudent() {

		List<Student> save = studentRepository.findAll();
		return new ResponseEntity<List<Student>>(save, HttpStatus.OK);

	}

}
