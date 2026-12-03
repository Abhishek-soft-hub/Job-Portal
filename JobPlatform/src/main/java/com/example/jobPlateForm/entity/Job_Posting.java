package com.example.jobPlateForm.entity;

import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.jobPlateForm.enums.JobStatus;
import com.example.jobPlateForm.enums.JobType;
import com.example.jobPlateForm.enums.WorkMode;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Data
@Table(name = "job_postings")
public class Job_Posting {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false)
	private String title;

	@Column(nullable = false)
	private String companyName;

	private String department;

	private String industry;

	@Column(nullable = false, columnDefinition = "TEXT")
	private String jobDescription;

	@Column(columnDefinition = "TEXT")
	private String responsibilities;

	@Column(columnDefinition = "TEXT")
	private String requirements;

	@Column(columnDefinition = "TEXT")
	private String qualifications;

	@Column(columnDefinition = "TEXT")
	private String aboutCompany;

	private int minExperience;

	private int maxExperience;

	private double minSalary;

	private double maxSalary;

	private String salaryCurrency;

	@Enumerated(EnumType.STRING)
	private JobType jobType;

	@Enumerated(EnumType.STRING)
	private WorkMode workMode;

	@Enumerated(EnumType.STRING)
	private JobStatus status;

	private String country;

	private String state;

	private String city;

	private String location;

	@ElementCollection
	@CollectionTable(name = "job_required_skills", joinColumns = @JoinColumn(name = "job_id"))
	@Column(name = "skill")
	private List<String> requiredSkills;

	private int vacancies;

	private LocalDate postedDate;

	private LocalDate applicationDeadline;

	private boolean urgentHiring;

	private LocalDateTime updatedAt;
}