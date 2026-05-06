package com.hiretrack.hiretrack.dto;

import lombok.Data;

@Data
public class JobResponse {
    private Long id;
    private String title;
    private String location;
    private String jobType;
    private String description;
    private String employerName;
}