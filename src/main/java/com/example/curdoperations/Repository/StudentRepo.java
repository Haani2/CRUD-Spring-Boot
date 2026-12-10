package com.example.curdoperations.Repository;

import com.example.curdoperations.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student,Long> {

//    public Student saveToDB(Student student){
//        //save to db
//        System.out.println("inside student repo");
//        return null;
//    }

}
