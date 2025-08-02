package com.example.securityInSpring.Controller;


import com.example.securityInSpring.Entity.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")

public class StudentController {

    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "Kenu", 70),
            new Student(2, "kiran", 49)
    ));

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping
    public List<Student> getStudents(){
        return students;
    }
    @PostMapping
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
