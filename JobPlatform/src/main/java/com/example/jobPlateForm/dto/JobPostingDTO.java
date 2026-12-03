package com.example.jobPlateForm.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.jobPlateForm.enums.JobStatus;
import com.example.jobPlateForm.enums.JobType;
import com.example.jobPlateForm.enums.WorkMode;

import lombok.Data;

@Data
public class JobPostingDTO {

    private int id;

    private String title;
    private String companyName;
    private String department;
    private String industry;

    private String jobDescription;
    private String responsibilities;
    private String requirements;
    private String qualifications;
    private String aboutCompany;

    private int minExperience;
    private int maxExperience;

    private double minSalary;
    private double maxSalary;
    private String salaryCurrency;

    private JobType jobType;
    private WorkMode workMode;
    private JobStatus status;

    private String country;
    private String state;
    private String city;
    private String location;

    private List<String> requiredSkills;

    private int vacancies;

    private LocalDate postedDate;
    private LocalDate applicationDeadline;

    private boolean urgentHiring;

    private LocalDateTime updatedAt;

  
}

