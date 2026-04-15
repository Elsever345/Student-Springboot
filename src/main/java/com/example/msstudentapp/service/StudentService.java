package com.example.msstudentapp.service;

import com.example.msstudentapp.dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    List<StudentDto> students= new ArrayList<StudentDto>();

    public List<StudentDto> getStudents(){
        return students;
    }

    public StudentDto getStudentById(int id){
        return students.stream().
                filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void createStudent(StudentDto studentDto){
        students.add(studentDto);
    }

    public void updateStudent(int id, StudentDto studentDto){
        StudentDto student=getStudentById(id);
        if(student!=null){
            student.setName(studentDto.getName());
            student.setAge(studentDto.getAge());
            student.setEmail(studentDto.getEmail());
        }
    }

    public void deleteStudent(int id){
        StudentDto student=getStudentById(id);
        students.remove(student);
    }

}
