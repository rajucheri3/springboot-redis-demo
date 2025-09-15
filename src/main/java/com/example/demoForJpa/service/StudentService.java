package com.example.demoForJpa.service;

import com.example.demoForJpa.entity.Student;
import com.example.demoForJpa.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public Student createStudent(Student student) {
//        System.out.println("first");
        return studentRepo.save(student);
    }

    public Student getStudent(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student updateStudent(Long id, Student student) {
        Student student21265 = studentRepo.findById(id).orElse(null);
        if(student21265 != null) {
            student21265.setStudentName(student.getStudentName());
            student21265.setStudentEmail(student.getStudentEmail());
            student21265.setStudentAddress(student.getStudentAddress());
            return studentRepo.save(student21265);
        }
        return null;
//        return studentRepo.findById(id).map(existingStudent -> {
//            existingStudent.setStudentName(student.getStudentName());
//            existingStudent.setStudentEmail(student.getStudentEmail());
//            existingStudent.setStudentAddress(student.getStudentAddress());
//            return studentRepo.save(existingStudent);
//        }).orElse(null);
    }

    public Student deleteStudent(Long id) {
        Student student = studentRepo.findById(id).orElse(null);
        if (student != null) {
            studentRepo.delete(student);
            return student;
        }
        return null;
    }
}
