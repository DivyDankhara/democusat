package com.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="students")
public class student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(nullable=false,length=50)
	private String name;
	@Column(unique=true)
	private String email;
	private double marks;
	@Transient
	private String grade;
	
	public student() {
		
	}
	public student(String name, String email, double marks) {
		this.name = name;
		this.email = email;
		this.marks = marks;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id=id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks=marks;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade=grade;
	}
	@PrePersist
	public void beforeInsert() {
		System.out.println("Student is going to be inserted...");
	}
	@PostPersist
	public void afterInsert() {
		System.out.println("Student inserted successfullay.");
	}
	public String toString() {
		return "Student[id="+id+", name="+name+", email="+email+",marks="+marks+", grade="+grade+"]";
	}

}
