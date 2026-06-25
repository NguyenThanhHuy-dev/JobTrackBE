package com.example.jobtrackerbe.controller;


import com.example.jobtrackerbe.dto.JobApplicationDTO;
import com.example.jobtrackerbe.entity.JobApplication;
import com.example.jobtrackerbe.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/applications")
@CrossOrigin(origins = "http://localhost:5173")
public class JobApplicationController {
    @Autowired
    private JobApplicationService jobService;

    @PostMapping
    public ResponseEntity<JobApplication> create(@RequestBody JobApplicationDTO dto) {
        JobApplication created = jobService.createApplication(dto);
        return ResponseEntity.ok(created);

    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAll() {
        return ResponseEntity.ok(jobService.getAllApplications());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        jobService.deleteApplication(id);
        return ResponseEntity.ok("Đã xóa hồ sơ thành công!");
    }

    @GetMapping("/filter")
    public ResponseEntity<List<JobApplication>> FilterByStatus(@RequestParam String status) {
        return ResponseEntity.ok(jobService.getApplicationsByStatus(status));
    }

}
