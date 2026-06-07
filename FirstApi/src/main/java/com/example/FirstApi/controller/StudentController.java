package com.example.FirstApi.controller;


import com.example.FirstApi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class StudentController {
    @Autowired
    StudentService student;

    @PostMapping("create")
    public String student(){
       return student.studentDetails();
    }
}
