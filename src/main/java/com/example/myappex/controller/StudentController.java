package com.example.myappex.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.myappex.model.Student;
import com.example.myappex.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	
	@GetMapping("/student")
	public ResponseEntity<List<Student>> getAllStudent(){
		
		return new ResponseEntity<>(service.getAllStudent(),HttpStatus.OK);
	}
	
	@PostMapping("/student")
	public ResponseEntity<String> createStudent(@RequestBody Student stud){
		return new ResponseEntity<>(service.createStudent(stud),HttpStatus.CREATED);
	}
	
	@GetMapping("student/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable("id") int id){
		Student s=service.getStudentById(id);
		if(s!=null)
			return new ResponseEntity<>(s,HttpStatus.OK);
		else
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);  
	}
	
	@PutMapping("/student")
	public ResponseEntity<String> updateStudent(@RequestBody Student stud){
			return new ResponseEntity<>(service.updateStudent(stud),HttpStatus.OK);
		
	}
	
	@DeleteMapping("/student/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable int id){
			return new ResponseEntity<>(service.deleteStudent(id),HttpStatus.OK);
		
	}

}
