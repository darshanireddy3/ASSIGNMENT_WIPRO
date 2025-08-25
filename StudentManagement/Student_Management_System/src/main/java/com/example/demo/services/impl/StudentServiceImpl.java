package com.example.demo.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;
import com.example.demo.services.StudentService;
@Service
public class StudentServiceImpl implements StudentService{
	private StudentRepo sturepo;
	
	public StudentServiceImpl(StudentRepo sturepo) {
		super();
		this.sturepo = sturepo;
	}

	public List<Student> getAlLStudent(){
		
		return sturepo.findAll();
	}
	public Student saveStudent(Student stu) {
		// TODO Auto-generated method stub
		return sturepo.save(stu);
	}
	public Student UpdateStudent(Student stu) {
		// TODO Auto-generated method stub
		return sturepo.save(stu);
	}

	@Override
	public Student getById(Long id) {
		// TODO Auto-generated method stub
		return sturepo.findById(id).get();
	}

}
