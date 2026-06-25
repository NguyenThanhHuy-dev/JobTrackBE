package com.example.jobtrackerbe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StatusCountDTO {
    private String statusName;
    private Long count;
}
