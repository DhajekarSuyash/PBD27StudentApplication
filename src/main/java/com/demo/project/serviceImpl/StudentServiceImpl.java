package com.demo.project.serviceImpl;

import com.demo.project.entity.Student;
import com.demo.project.exception.StudentNotFoundException;
import com.demo.project.repository.StudentRepository;
import com.demo.project.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
public class StudentServiceImpl implements StudentService
{
    @Autowired
    private StudentRepository studentRepository;

    @Value("${db.name}")
    private String dbName;

    @Override
    public Student saveStudent(Student st) {
        // 4 fields -> 3 field correct and 4th fild is not correct(dbName)

    log.info("Student object received in serviceImpl with name : " +st.getName());
        st.setDbName(dbName);


      Student student  =  studentRepository.save(st);
      log.info("Student saved with id : " + student.getId());
        return student;
    }

    @Override
    public List<Student> getAllStudent() {
       List<Student> allStudent = studentRepository.findAll();
     return allStudent;
    }

    @Override
    public Student getById(int id) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with Id : " +id));
        return s;
    }

    @Override
    public String deleteById(int id) {
        studentRepository.deleteById(id);
        String msg = "Student deleted successfully with id : " +id;
        return msg;
    }

    @Override
    public Student updateStudent(int id, Student newStudent) {
        //1. Get Student from database which needs to be updated
        Student student = studentRepository.findById(id).orElseThrow(() -> new NullPointerException("Enter valid id"));

        //2. update existing student
        student.setName(newStudent.getName());
        student.setCity(newStudent.getCity());

        //3. save updated student
        studentRepository.save(student);

        return student;
    }
}
