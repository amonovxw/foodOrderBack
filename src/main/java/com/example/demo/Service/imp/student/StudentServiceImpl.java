package com.example.demo.Service.imp.student;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final UserRepo userRepo;

    @Override
    public List<User> allStudents() {
        return userRepo.findAll();
    }

    @Override
    public void deleteStudent(UUID id) {
        userRepo.deleteById(id);
    }
}
