package com.studentdetails.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.studentdetails.entity.Student;
import com.studentdetails.repository.StudentRepository;

@Repository
public class StudentDao {
	

	@Autowired
	StudentRepository sr;
	public List<Student> postmed(List<Student> s) {
		// TODO Auto-generated method stub
		return sr.saveAll(s);
	}
	public Student getage(int age) {
		
		return sr.getage(age);
	}
	public List<Student> getall() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

}
