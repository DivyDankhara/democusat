package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.student;
import com.demo.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	StudentRepository repository;
	
	public student saveStudent(student students) {
		return repository.save(students);
	}
	public List<student> getStudents(){
		return repository.findAll();
	}
}
