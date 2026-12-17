package com.demo.project.service;

import com.demo.project.entity.Student;

import java.util.List;

public interface StudentService {
    // POst Student / Add student
    Student saveStudent(Student st);

    // Get ALL Data
    List<Student> getAllStudent();

    //get by id
    Student getById(int id);

    //Delete by Id
    String deleteById(int id);

    Student updateStudent(int id , Student newStudent);
}
