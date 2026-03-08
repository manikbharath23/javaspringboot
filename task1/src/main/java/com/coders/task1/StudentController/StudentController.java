package com.coders.task1.StudentController;

import org.springframework.web.bind.annotation.*;

@RestController

public class StudentController {

    @GetMapping("/test")
    public String test() {
        return "running!";
    }

    // GET 
    @GetMapping("/details")
    public String details() {
        return "Student details fetched";
    }

    // POST
    @PostMapping("/create")
    public String createStudent() {
        return "Student created successfully";
    }

    // PUT 
    @PutMapping("/update")
    public String updateStudent() {
        return "Student fully updated";
    }

    // PATCH 
    @PatchMapping("/modify")
    public String modifyStudent() {
        return "Student partially updated";
    }

    // DELETE
    @DeleteMapping("/delete")
    public String deleteStudent() {
        return "Student deleted successfully";
    }
}