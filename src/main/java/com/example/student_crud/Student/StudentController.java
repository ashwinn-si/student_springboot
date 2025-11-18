package com.example.student_crud.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {
    private final StudentService studentService;

    @Autowired
    StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    //need to return a proper status code, message and data
    @GetMapping("/get-all-students")
    List<Student> getAllStudents(){
        return studentService.getAllStudent();
    }

    @PostMapping("/add-student")
    void addStudents(@RequestBody Student student){
        studentService.addStudent(student);
    }

    @DeleteMapping("/delete-student/{rollNumber}")
    void deleteStudents(@PathVariable String rollNumber){
        studentService.deleteStudent(rollNumber);
    }

    @GetMapping("/get-student")
    Optional<Student> getStudentDetails(
            @RequestParam(required = false) String fatherName,
            @RequestParam(required = false) String motherName,
            @RequestParam(required = false) String name
    ){
        if(fatherName == null && motherName == null && name == null){
            return null;
        }

        if(fatherName == null && motherName == null){
            return studentService.getStudentByName(name);
        }else if(fatherName == null && name == null){
            return studentService.getStudentByMotherName(motherName);
        }else if(name == null && motherName == null){
            return studentService.getStudentByFatherName(fatherName);
        }else{
            //proper error handling needed
            return null;
        }
    }
    @PatchMapping("/update-student/{rollNumber}")
    void updateStudentDetails(
            @RequestParam(required = false) String fatherName,
            @RequestParam(required = false) String motherName,
            @RequestParam(required = false) String name,
            @PathVariable String rollNumber
    ) {
        studentService.updateStudent(rollNumber,
                Optional.ofNullable(fatherName),
                Optional.ofNullable(motherName),
                Optional.ofNullable(name));
    }
}