package com.varadha.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // GET - fetch all students
    @GetMapping
    public List<student> getAll() {
        return studentService.getAllStudents();
    }

    // GET by ID
    @GetMapping("/{id}")
    public student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    // POST - add student
    @PostMapping
    public String addStudent(@Valid @RequestBody student student) {
        return studentService.addStudent(student);
    }

    // PUT - update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable Integer id,@Valid @RequestBody student updatedStudent) {
        return studentService.updateStudent(id, updatedStudent);
    }

    // DELETE - remove student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        return studentService.deleteStudent(id);
    }
}
