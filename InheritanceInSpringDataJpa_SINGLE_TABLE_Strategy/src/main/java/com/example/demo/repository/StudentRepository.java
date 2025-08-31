package com.example.demo.repository;

import java.util.List;

import com.example.demo.entity.Student;

public interface StudentRepository extends BaseRepository<Student> {
    List<Student> findByStudentSchoolName(String studentSchoolName);
}
