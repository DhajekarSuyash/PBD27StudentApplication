package com.demo.project.controller;

import com.demo.project.entity.Student;
import com.demo.project.service.StudentService;
import jakarta.servlet.ServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/addStudent")
    public ResponseEntity<Student> getStudent(@RequestBody Student student){
        log.info("Request received for saving student");
        Student studentRecevied = studentService.saveStudent(student);
        log.info("Student saved succesfully : " +studentRecevied.getId());
        return new ResponseEntity<>(studentRecevied , HttpStatus.OK);
    }

    @GetMapping("/allStudent")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> allStudent = studentService.getAllStudent();
        return new ResponseEntity<>(allStudent , HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<Student> getById(@PathVariable int id){
     Student student = studentService.getById(id);
     return new ResponseEntity<>(student , HttpStatus.FOUND);
    }

    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteById(@PathVariable int id){
        String msg = studentService.deleteById(id);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student newStudent){
        Student student = studentService.updateStudent(id , newStudent);
        return new ResponseEntity<>(student , HttpStatus.OK);
    }






}
