package com.example.curdoperations.Controller;

import com.example.curdoperations.Entity.Student;
import com.example.curdoperations.Service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService; //Student service dependency
    public StudentController (StudentService service){
        this.studentService=service;
    }

    @PostMapping("/create") //post request mapping with create end point
    public String createStudent(@RequestBody Student student){
      Student createdStudent = studentService.saveStudent(student);
        System.out.println("inside student controller");
      return "Student Created";
    }

}
