package com.example.database.controller;

import com.example.database.model.Student;
import com.example.database.service.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class StudentController {

    @Autowired
    StudentServices student;

    @GetMapping("/student")
    public List<Student> getStudents() {
        return student.getStudents();
    }

    @GetMapping("/student/{id}")
    public Student findById(@PathVariable int id) {
        return student.geStudentById(id);
    }


//    @PostMapping("/details")
//    public String setStudent(@RequestBody Student stud)
//    {
//        boolean flag = setStudent(stud);
//        if(flag)
//            return "successful";
//        else
//            return "failed to update";
//    }
}
