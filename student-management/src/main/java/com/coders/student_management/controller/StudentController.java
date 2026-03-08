package com.coders.student_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.coders.student_management.StudentEntity.Student;
import com.coders.student_management.service.StudentService;

@RestController
public class StudentController {
	  @Autowired
	    StudentService service;

	    @PostMapping
	    public Student addStudent(@RequestBody Student s){
	        return service.saveStudent(s);
	    }

	    @GetMapping
	    public List<Student> getAllStudents(){
	        return service.getAllStudents();
	    }

	    @GetMapping("/{id}")
	    public Student getStudent(@PathVariable int id){
	        return service.getStudentById(id);
	    }

	    @PutMapping
	    public Student updateStudent(@RequestBody Student s){
	        return service.updateStudent(s);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable int id){
	        service.deleteStudent(id);
	        return "Student deleted";
	    }
}
