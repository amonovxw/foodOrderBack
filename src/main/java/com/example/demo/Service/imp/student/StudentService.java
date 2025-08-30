package com.example.demo.Service.imp.student;

import com.example.demo.entity.User;

import java.util.List;
import java.util.UUID;

public interface StudentService {
    List<User> allStudents();

    void deleteStudent(UUID id);
}
