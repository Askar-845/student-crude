package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    // CREATE - Add a new student
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }
    
    // READ - Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    // READ - Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    // READ - Get student by email
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
    
    // UPDATE - Update an existing student
    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> existingStudent = studentRepository.findById(id);
        
        if (existingStudent.isPresent()) {
            Student student = existingStudent.get();
            student.setName(studentDetails.getName());
            student.setEmail(studentDetails.getEmail());
            student.setPhoneNumber(studentDetails.getPhoneNumber());
            student.setAddress(studentDetails.getAddress());
            student.setGpa(studentDetails.getGpa());
            return studentRepository.save(student);
        }
        return null;
    }
    
    // DELETE - Delete a student by ID
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // DELETE - Delete all students
    public void deleteAllStudents() {
        studentRepository.deleteAll();
    }
}
