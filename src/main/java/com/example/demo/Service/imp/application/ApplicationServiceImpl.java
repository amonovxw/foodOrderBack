package com.example.demo.Service.imp.application;

import com.example.demo.entity.Application;
import com.example.demo.repository.ApplicationRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepo applicationRepo;

    @Override
    public List<Application> getAllApplications() {
        return applicationRepo.findAll();
    }

    @Override
    public Application createApplication(Application application) {
        return applicationRepo.save(application);
    }

    @Override
    public void deleteApplication(UUID id) {
        applicationRepo.deleteById(id);
    }
}
