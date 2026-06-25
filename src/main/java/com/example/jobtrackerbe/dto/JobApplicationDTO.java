package com.example.jobtrackerbe.dto;

import lombok.Data;

@Data
public class JobApplicationDTO {
    private String companyName;
    private String position;
    private String jobUrl;
    private String appliedDate;
    private String notes;
    private String statusName;

}
