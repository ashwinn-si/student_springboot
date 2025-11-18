package com.example.student_crud.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    void addStudent(Student student){
        // need to throw error if there two students existings with same roll number
        studentRepository.save(student);
    }

    void deleteStudent(String rollNumber){
        Optional<Student> existingStudent = studentRepository.findByRollNumber(rollNumber);
        if(existingStudent.isPresent()){
            studentRepository.deleteById(existingStudent.get().getId());
        }
        // need to throw error
    }

    //need to learn how to write get all similar student by name, fatherName, motherName, rollNumber and pagination
    List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    // if it is null return a proper error
    Optional<Student> getStudentByName(String name){
        return studentRepository.findByName(name);
    }

    Optional<Student> getStudentByFatherName(String fatherName){
        return studentRepository.findByFatherName(fatherName);
    }

    Optional<Student> getStudentByMotherName(String motherName){
        return studentRepository.findByMotherName(motherName);
    }
}
