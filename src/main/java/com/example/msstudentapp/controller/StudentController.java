package com.example.msstudentapp.controller;

import com.example.msstudentapp.dto.StudentDto;
import com.example.msstudentapp.service.StudentService;
import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpRequest;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<StudentDto> getStudents(){
        return studentService.getStudents();
    }

    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createStudent(@RequestBody StudentDto studentDto){
        studentService.createStudent(studentDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateStudent(@PathVariable int id, @RequestBody StudentDto studentDto){
        studentService.updateStudent(id, studentDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable int id){
        studentService.deleteStudent(id);
    }

}
