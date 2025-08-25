package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Student;
import com.example.demo.services.StudentService;

@Controller
public class StudentController {
	private StudentService stus;

	public StudentController(StudentService stus) {
		super();
		this.stus = stus;
	}
	//Handler Method for displaying the list of students in the mode and view
	@GetMapping("/studentsdata")
	public String ViewStu(Model model)
	{
		model.addAttribute("studentsdata",stus.getAlLStudent());
		return "studentsdata";
	}
	
	//Handling Method  for the creating new students
	@GetMapping("/studentsdata/new")
	public String CreatingStudentData(Model model)
	{
		Student stu=new Student();
		model.addAttribute("newstudentdata",stu);
		return "create_student";
	}
	@PostMapping("/csd")
	public String saveStudent(@ModelAttribute("newstudentdata") Student stu)
	{
		stus.saveStudent(stu);
		return "redirect:/studentsdata";
	}
	@GetMapping("/studentsdata/edit/{id}")
	public String editStudentData(@PathVariable Long id, Model model)
	{
		model.addAttribute("updatestudentdata",stus.getById(id));
		return "edit";
	}
	@PostMapping("/studentsdata/{id}")
	public String updateStudent(@PathVariable Long id,@ModelAttribute("updatestudentdata") Student stu)
	{
		Student existingStudentDetails =stus.getById(id);
		existingStudentDetails.setId(stu.getId());
		existingStudentDetails.setRollNo(stu.getRollNo());
		existingStudentDetails.setFirstName(stu.getFirstName());
		existingStudentDetails.setLastName(stu.getLastName());
		stus.UpdateStudent(existingStudentDetails);
		return "redirect:/studentsdata";
	}
}
