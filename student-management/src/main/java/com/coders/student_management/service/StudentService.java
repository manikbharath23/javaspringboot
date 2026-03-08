package com.coders.student_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.student_management.StudentEntity.Student;
import com.coders.student_management.StudentRepostiory.StudentRepository;


@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    public Student saveStudent(Student s){
        return repo.save(s);
    }

    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student getStudentById(int id){
        return repo.findById(id).orElse(null);
    }

    public Student updateStudent(Student s){
        return repo.save(s);
    }

    public void deleteStudent(int id){
        repo.deleteById(id);
    }
}