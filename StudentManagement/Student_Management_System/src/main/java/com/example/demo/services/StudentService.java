package com.example.demo.services;

import java.util.List;

import com.example.demo.entity.Student;

public interface StudentService {
	List<Student> getAlLStudent();
	Student saveStudent(Student stu);
	Student UpdateStudent(Student stu);
	Student getById(Long id);
}
