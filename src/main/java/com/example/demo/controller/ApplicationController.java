package com.example.demo.controller;

import com.example.demo.Service.imp.application.ApplicationService;
import com.example.demo.entity.Application;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/api/application")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @GetMapping("/get")
    public HttpEntity<?> getAllApplications(){
        return new ResponseEntity<>(applicationService.getAllApplications(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public HttpEntity<?> addApplication(@RequestBody Application application){
        applicationService.createApplication(application);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteApplication(@PathVariable UUID id){
        applicationService.deleteApplication(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
