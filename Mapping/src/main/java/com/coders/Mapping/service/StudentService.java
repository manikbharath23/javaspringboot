package com.coders.Mapping.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.coders.Mapping.entity.Student;

@Service
public class StudentService {
List<Student> list=new ArrayList<Student>(Arrays.asList(
	new Student(1,"abhi",22,88),
	new Student(2,"shyam",23,98),
	new Student(3,"ram",23,87),
	new Student(4,"firoz",24,78)
	));

public List<Student> getAllStudents() {
	return list;
}

public Student addStudent(Student s) {
	list.add(s);
	return s ;

}

public Student insertStudent(Student s) {
	return s;
	
}
public Student updateStudent(int id, Student s) {

    for(Student st : list) {

        if(st.getId() == id) {
            st.setName(s.getName());
            st.setAge(s.getAge());
            st.setMarks(s.getMarks());
            return st;
        }
    }
    return null;
}

public Student updateMarks(int id, Student s) {
	// TODO Auto-generated method stub
	return null;
}

public String deleteStudent(int id) {
	// TODO Auto-generated method stub
	return null;
}
}