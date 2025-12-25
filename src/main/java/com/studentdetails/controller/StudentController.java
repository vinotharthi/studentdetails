package com.studentdetails.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentdetails.entity.Student;
import com.studentdetails.exception.AgeNotFoundException;
import com.studentdetails.service.StudentService;

@RestController
@RequestMapping(value="/stud/api")
public class StudentController {
	@Autowired
	StudentService ss ;
	@PostMapping(value="/postMed")
	public List<Student> postmed(@RequestBody List<Student> s){
		return ss.postmed(s);
	}
	@GetMapping(value="/getMed/{age}")
	public Student getage(@PathVariable int age)throws AgeNotFoundException{
		return ss.getage(age);
	}
	@GetMapping(value="getAll")
	public List<Student> getall(){
		return ss.getall();
	}

}
