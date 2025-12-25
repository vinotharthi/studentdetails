package com.studentdetails.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentdetails.dao.StudentDao;
import com.studentdetails.entity.Student;
import com.studentdetails.exception.AgeNotFoundException;

@Service
public class StudentService {
	@Autowired
	StudentDao sd;

	public List<Student> postmed(List<Student> s) {
		
		return sd.postmed(s);
	}
	public Student getage(int age) throws AgeNotFoundException  {
		Student x=sd.getage(age);
//		a.forEach(x->{
		if(x==null || x.getAge()<18 ) {
			
			throw new AgeNotFoundException("Not Eligible for Vote");
		}
	
			return sd.getage(age);
			
		
		
	}
	public List<Student> getall() {
		// TODO Auto-generated method stub
		return sd.getall();
	}

}
