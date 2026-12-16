package com.demo.project.serviceImpl;

import com.demo.project.entity.Student;
import com.demo.project.repository.StudentRepository;
import com.demo.project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService
{
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student st) {
      Student student  =  studentRepository.save(st);
        return student;
    }
}
