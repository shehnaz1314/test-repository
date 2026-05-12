package com.ibm.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.ibm.dto.StudentDto;
import com.ibm.entity.Student;
import com.ibm.repository.StudentRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class StudentService {

	private StudentRepository repository;
	private ModelMapper mapper;
	
	public StudentDto addStudent(StudentDto s) {
		Student std = mapper.map(s, Student.class);
		return mapper.map(repository.save(std), StudentDto.class);
	}

}
