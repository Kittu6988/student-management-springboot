package com.varadha.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // GET all students
    public List<student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET by ID
    public student getStudentById(Integer id) {
        return studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // POST - add student
    public String addStudent(student student) {
        studentRepository.save(student);
        return "Student added successfully!";
    }

    // PUT - update student
    public String updateStudent(Integer id, student updatedStudent) {
        student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));
        student.setName(updatedStudent.getName());
        student.setDepartment(updatedStudent.getDepartment());
        studentRepository.save(student);
        return "Student updated successfully!";
    }


    // DELETE - remove student
    public String deleteStudent(Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
        return "Student deleted successfully!";
    }
    
}
