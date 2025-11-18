package com.example.student_crud.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByRollNumber(String rollNumber);
    Optional<Student> findByFatherName(String fatherName);
    Optional<Student> findByMotherName(String motherName);
    Optional<Student> findByName(String name);
}
