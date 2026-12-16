package com.demo.project.controller;

import com.demo.project.entity.Student;
import com.demo.project.service.StudentService;
import jakarta.servlet.ServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/student")
    public ResponseEntity<Student> getStudent(){
        Student s = new Student();
        s.setId(101);
        s.setName("RAM");
        s.setCity("PUNE");

        return new ResponseEntity<>(s ,HttpStatus.OK);
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Student> getStudent(@RequestBody Student student){
        Student studentRecevied = studentService.saveStudent(student);
        return new ResponseEntity<>(studentRecevied , HttpStatus.OK);
    }




}
