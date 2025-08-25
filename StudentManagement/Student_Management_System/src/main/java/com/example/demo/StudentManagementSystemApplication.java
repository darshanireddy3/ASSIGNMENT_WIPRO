package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;
@SpringBootApplication
public class StudentManagementSystemApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);
	}
	@Autowired
	private StudentRepo studentRepository;

	@Override
	public void run(String... args) throws Exception {
		
		 studentRepository.deleteAll();
		 
		 studentRepository.save(new Student("Sai", "Reddy", 1234));
	        studentRepository.save(new Student("Kiran", "Kumar", 5678));
	        studentRepository.save(new Student("Anil", "Sharma", 9101));

	        System.out.println("✅ New student records inserted!");
			
		
	}

}
