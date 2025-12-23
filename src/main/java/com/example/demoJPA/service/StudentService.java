package com.example.demoJPA.service;

import com.example.demoJPA.model.Student;
import com.example.demoJPA.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository sr;

    public List<Student> getAllStudent() {
        return sr.findAll();
    }

    public void addStudents(Student stu) {
        sr.save(stu);
    }
    public Student getStudentByRno(int rno){
    return sr.findById(rno).orElse(new Student());
    }
    public void updateStudent(Student stu) {
        sr.save(stu);
    }

    public void deleteStudents(int rno) {
        sr.deleteById(rno);
    }
    public void deleteAllStudent(){
        sr.deleteAll();
    }

    public List<Student> getStudentByTechnology(String str) {
        return sr.findByTechnology(str);
    }
    public List<Student> getStudentByGenderAndTechnology(String gender, String technology) {
        return sr.findByGenderAndTechnology(gender,technology);
    }
}