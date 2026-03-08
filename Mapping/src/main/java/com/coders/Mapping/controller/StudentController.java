package com.coders.Mapping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.coders.Mapping.entity.Student;
import com.coders.Mapping.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	StudentService service;
	
	@GetMapping("/student")
	public List<Student> getStudents(){
		return service.getAllStudents() ;
	}
	
//	@PostMapping("/student")
//	public Student insertStudent() {
//		Student s=new Student(5,"shalini",22,78);  
//		return service.addStudent(s);
//	}
	 @PostMapping("/student")
	    public Student insertStudent(@RequestBody Student s) {
	        return service.addStudent(s);
	    }
	 
	 
	 @PutMapping("/student/{id}")
	 public Student updateStudent(@PathVariable int id, @RequestBody Student s) {
	     return service.updateStudent(id, s);
	 }
	 
	 @PatchMapping("/student/{id}")
	 public Student updateMarks(@PathVariable int id, @RequestBody Student s) {
	     return service.updateMarks(id, s);
	 }
	 
	 @DeleteMapping("/student/{id}")
	 public String deleteStudent(@PathVariable int id) {
	     return service.deleteStudent(id);
	 }
}
