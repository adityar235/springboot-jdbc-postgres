package com.example.database.service;

import com.example.database.model.Student;
import com.example.database.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServices {

    @Autowired
    private StudentRepo repo;

    public List<Student> getStudents() {

        return repo.getAll();
    }

    public Student geStudentById(int id) {

        return repo.getById(id);
    }
}
