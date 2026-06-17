package com.example.myappex.service;

import java.util.List;

import com.example.myappex.model.Student;

public interface StudentService {

	List<Student> getAllStudent();

	String createStudent(Student stud);

	Student getStudentById(int id);

	String updateStudent(Student stud);

	String deleteStudent(int id);

}
