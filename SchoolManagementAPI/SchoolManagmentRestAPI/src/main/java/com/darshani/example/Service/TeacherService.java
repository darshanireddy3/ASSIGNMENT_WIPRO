package com.darshani.example.Service;

import java.util.List;

import com.darshani.example.entities.Teacher;

public interface TeacherService {

	List<Teacher> getAll();

	List<Teacher> getByQualification(String q);

	List<Teacher> getByExperience(int min);

}