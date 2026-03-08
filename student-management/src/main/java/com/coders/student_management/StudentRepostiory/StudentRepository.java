package com.coders.student_management.StudentRepostiory;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.coders.student_management.StudentEntity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{

    List<Student> findByName(String name);

    List<Student> findByAge(int age);

    List<Student> findByMarksGreaterThan(int marks);

    @Query("SELECT s FROM Student s WHERE s.age>?1")
    List<Student> getStudentsAgeGreater(int age);

}