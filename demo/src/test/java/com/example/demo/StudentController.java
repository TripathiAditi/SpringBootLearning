package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.repository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api")
public class StudentController {
    @Autowired
    studentRepository repo;
    //get all students
    // -> localhost:8080/students
    @GetMapping("/students")
    public List<Student> getAllStudents(){
       List<Student> students = repo.findAll();
        return students;
    }
    //localhost:8080/students/1
    @GetMapping("/students/{id}")
    public Student getDetail(@PathVariable int id){
        Student details = repo.findById(id).get();
        return details;
    }
    //CREATE NEW STUDENT
    @PostMapping("/student/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public void createStudent(@RequestBody Student student){
       repo.save(student);
    }
    //update student detail -> to update details we need to pass id also
 //step1: fetch the detail of student whose roll num = 1
@PutMapping("/student/update/{id}")
    public Student updateStudents(@PathVariable int id){
        //Now need to update detail By id
        Student student = repo.findById(id).get();
        student.setName("Poonam");
        student.setPercentage(92);
        repo.save(student);
        return student;
}

}
