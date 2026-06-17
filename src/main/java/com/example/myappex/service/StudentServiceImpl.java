package com.example.myappex.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.myappex.model.Student;
import com.example.myappex.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{
	@Autowired
	private StudentRepository dao;

	@Override
	public List<Student> getAllStudent() {
		
		return dao.findAll();
	}

	@Override
	public String createStudent(Student stud) {
		dao.save(stud);
		return "Data Saved...";
	}

	@Override
	public Student getStudentById(int id) {
		// TODO Auto-generated method stub
		return dao.findById(id).orElse(null);
	}

	@Override
	public String updateStudent(Student stud) {
		// TODO Auto-generated method stub
		 dao.save(stud);
		 return "Data Updated...";
	}

	@Override
	public String deleteStudent(int id) {
		// TODO Auto-generated method stub
		dao.deleteById(id);
		return "Data Deleted...";
	}

}
