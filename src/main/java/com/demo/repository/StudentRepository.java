package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.student;

public interface StudentRepository extends JpaRepository<student, Integer>{

}
