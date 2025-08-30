package com.example.demo.Service.imp.application;

import com.example.demo.entity.Application;

import java.util.List;
import java.util.UUID;

public interface ApplicationService {
    List<Application> getAllApplications();

    Application createApplication(Application application);

    void deleteApplication(UUID id);
}
