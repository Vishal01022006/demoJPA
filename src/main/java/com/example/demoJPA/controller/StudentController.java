package com.example.demoJPA.controller;

import com.example.demoJPA.model.Student;
import com.example.demoJPA.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService s;

    @GetMapping("Students")
    public List<Student> getAllStudent() {
        return s.getAllStudent();
    }

    //        @PostMapping("Students")
//        public Student addStudents(Student str){
//            return s.addStudents();
//        }
    @PostMapping("/Students")
    public String addStudent(@RequestBody Student stu) {
        s.addStudents(stu);
        return "ADDED";
    }

    @GetMapping("/Students/{rno}")
    public Student getStudentByRno(@PathVariable("rno") int rno) {
        return s.getStudentByRno(rno);
    }

    @PutMapping("Students")
    public String updateString(@RequestBody Student stu) {
        s.updateStudent(stu);
        return "updated";
    }

    @DeleteMapping("/Students/{rno}")
    public String deleteStudent(@PathVariable int rno) {
        s.deleteStudents(rno);
        return "DELETED";
    }

    @DeleteMapping("/Students/clear")
    public String deleteAllStudent() {
        s.deleteAllStudent();
        return "All Students Are Deleted";
    }

    @GetMapping("/Students/technology/{tech}")
    public List<Student> getStudentByTechnology(@PathVariable("tech") String str) {
        return s.getStudentByTechnology(str);
    }
    @PostMapping("/Students/filter")
    public List<Student>getStudentByGenderAndTechnology(@Param("gender")String gender, @Param("technology") String technology){
        return s.getStudentByGenderAndTechnology(gender,technology);
    }
}
