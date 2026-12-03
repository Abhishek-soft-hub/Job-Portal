package com.example.jobPlateForm.service;

import com.example.jobPlateForm.dto.JobPostingDTO;

public interface JobPostingServices {

	public String postJob(JobPostingDTO jobPostingDTO);
	public String deleteJob(int id);
	public String updateJOb(int id);
	public JobPostingDTO getJob(int id);
	public JobPostingDTO getAllJobs();
}
