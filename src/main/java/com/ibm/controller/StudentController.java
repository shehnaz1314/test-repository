package com.ibm.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.dto.StudentDto;
import com.ibm.service.StudentService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/student")
@AllArgsConstructor
public class StudentController {

	private StudentService service;
	
	@PostMapping("/add")
	public StudentDto addStudent(@RequestBody StudentDto s) {
		return service.addStudent(s);
	}
	
	/*
	 * @GetMapping("/show") public List<Student>
	 */
	
	
}
