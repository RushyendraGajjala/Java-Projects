package com.rishi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_01")
public class Student {
	@Id
	@Column(name = "SID")
	private Integer id;
	
	@Column(name = "SNAME")
	private String name;
	
	@Column(name = "SCITY")
	private String city;
	
	
}