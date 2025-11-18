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

    public void updateStudent(
            String rollNumber,
            Optional<String> name,
            Optional<String> fatherName,
            Optional<String> motherName) {
        //error handling padikanum
        Student student = studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() -> new Error("Student Not Found: " + rollNumber));

        name.ifPresent(student::setName);
        fatherName.ifPresent(student::setFatherName);
        motherName.ifPresent(student::setMotherName);

        studentRepository.save(student);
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
