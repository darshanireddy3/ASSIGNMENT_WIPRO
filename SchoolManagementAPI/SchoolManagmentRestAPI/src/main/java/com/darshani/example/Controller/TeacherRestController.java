package com.darshani.example.Controller;

import com.darshani.example.entities.Teacher;
import com.darshani.example.Service.TeacherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/teachers")
public class TeacherRestController {
	
	@Autowired
	private TeacherService teacherService;

	@GetMapping("/getAllTeachers")
	public List<Teacher> getAll() {
		return teacherService.getAll();
	}

	@GetMapping("/qualification/{q}")
	public List<Teacher> byQualification(@PathVariable String q) {
		return teacherService.getByQualification(q);
	}

	@GetMapping("/experience/{min}")
	public List<Teacher> byExperience(@PathVariable int min) {
		return teacherService.getByExperience(min);
	}
}