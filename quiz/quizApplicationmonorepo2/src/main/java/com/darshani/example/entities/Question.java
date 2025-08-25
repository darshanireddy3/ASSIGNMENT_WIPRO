package com.darshani.example.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class Question {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String questionTitle;
	
	private String option1;
	
	private String option2;
	
	private String option3;
	
	private String option4;
	
	private String correctAnswer;

	@Enumerated(EnumType.STRING)
	@NotNull(message = "Difficulty level is required")
	private DifficultyLevel difficultyLevel;

	@Enumerated(EnumType.STRING)
	@NotNull(message = "Category is required")
	private Category category;

	public enum DifficultyLevel {
		EASY, MEDIUM, HARD
	}

	public enum Category {
		JAVA, SPRING, GIT, SPRINGBOOT

	}

}
