package com.example.jobtrackerbe.service;

import com.example.jobtrackerbe.dto.JobApplicationDTO;
import com.example.jobtrackerbe.entity.ApplicationStatus;
import com.example.jobtrackerbe.entity.JobApplication;
import com.example.jobtrackerbe.repository.ApplicationStatusRepository;
import com.example.jobtrackerbe.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JobApplicationService {
    @Autowired
    private JobApplicationRepository jobRepository;

    @Autowired
    private ApplicationStatusRepository statusRepository;

    public JobApplication createApplication(JobApplicationDTO dto) {
        ApplicationStatus status = statusRepository.findByStatusName(statusStringFormat(dto.getStatusName()))
                .orElseThrow(() -> new RuntimeException("Trạng thái tuyển dụng không hợp lệ"));
        JobApplication app = new JobApplication();
        app.setCompanyName(dto.getCompanyName());
        app.setPosition(dto.getPosition());
        app.setJobUrl(dto.getJobUrl());
        app.setNotes(dto.getNotes());
        app.setAppliedDate(LocalDate.parse(dto.getAppliedDate()));
        app.setStatus(status);

        return jobRepository.save(app);
    }

    public JobApplication updateApplication(Long id, JobApplicationDTO dto) {
        JobApplication existingApp = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ với ID:" + id));
        ApplicationStatus status = statusRepository.findByStatusName(statusStringFormat(dto.getStatusName()))
                .orElseThrow(() -> new RuntimeException("Trạng thái không hợp lệ!"));

        existingApp.setCompanyName(dto.getCompanyName());
        existingApp.setPosition(dto.getPosition());
        existingApp.setJobUrl(dto.getJobUrl());
        existingApp.setNotes(dto.getNotes());
        existingApp.setAppliedDate(LocalDate.parse(dto.getAppliedDate()));
        existingApp.setStatus(status);

        return jobRepository.save(existingApp);
    }

    public void deleteApplication(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy hồ sơ với ID: " + id);
        }
        jobRepository.deleteById(id);
    }

    // 5. Logic lọc hồ sơ theo trạng thái
    public List<JobApplication> getApplicationsByStatus(String statusName) {
        ApplicationStatus status = statusRepository.findByStatusName(statusStringFormat(statusName))
                .orElseThrow(() -> new RuntimeException("Trạng thái tìm kiếm không tồn tại!"));
        return jobRepository.findByStatusId(status.getId());
    }

    public List<JobApplication> getAllApplications() {
        return jobRepository.findAll();
    }

    private String statusStringFormat(String statusName) {
        return statusName == null ? "APPLIED" : statusName.toUpperCase().trim();
    }

}
