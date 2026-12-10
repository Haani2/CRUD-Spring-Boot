package com.example.curdoperations.Service;

import com.example.curdoperations.Entity.Student;
import com.example.curdoperations.Repository.StudentRepo;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
private StudentRepo studentRepo;
public StudentService(StudentRepo studentRepository){
    this.studentRepo=studentRepository;
}
    public Student saveStudent(Student studentreq) {
        //business logic
        //and then store in db
        Student datastored=studentRepo.save(studentreq);
        return datastored;
    }
}
