package com.example.student_crud.Student;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String name;
    private String rollNumber;
    private String fatherName;
    private String motherName;

    Student(String name, String rollNumber, String fatherName, String motherName){
        this.name = name;
        this.rollNumber = rollNumber;
        this.fatherName = fatherName;
        this.motherName = motherName;
    }

}
