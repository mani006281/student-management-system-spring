package com.mani.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mani.studentmanagement.entity.Student;
import com.mani.studentmanagement.repository.StudentRepository;


@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;


    // CREATE student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {

        return repository.save(student);
    }


    // GET all students
    @GetMapping
    public List<Student> getStudents() {

        return repository.findAll();
    }


    // GET student by ID
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {

        return repository.findById(id).get();
    }


    // UPDATE student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student newStudent) {

        Student student = repository.findById(id).get();

        student.setName(newStudent.getName());
        student.setEmail(newStudent.getEmail());
        student.setCourse(newStudent.getCourse());

        return repository.save(student);
    }


    // DELETE student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        repository.deleteById(id);

        return "Student Deleted Successfully";
    }

}