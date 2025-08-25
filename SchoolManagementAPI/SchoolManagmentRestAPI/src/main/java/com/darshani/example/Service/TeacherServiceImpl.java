package com.darshani.example.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.darshani.example.entities.Teacher;
import com.darshani.example.Repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository repo;

    public List<Teacher> getAll() {
        return repo.findAll();
    }

    public List<Teacher> getByQualification(String qualification) {
        return repo.findByQualificationNative(qualification);
    }

    public List<Teacher> getByExperience(int years) {
        return repo.findByExperienceGreaterThan(years);
    }
}
