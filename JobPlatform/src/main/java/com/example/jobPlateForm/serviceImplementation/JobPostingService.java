package com.example.jobPlateForm.serviceImplementation;

import org.springframework.stereotype.Service;

import com.example.jobPlateForm.dto.JobPostingDTO;
import com.example.jobPlateForm.entity.Job_Posting;
import com.example.jobPlateForm.repository.JobPostingRepository;
import com.example.jobPlateForm.service.JobPostingServices;

@Service
public class JobPostingService implements JobPostingServices {
	JobPostingRepository jobPostingRepository;

	public JobPostingService(JobPostingRepository jobPostingRepository) {
		this.jobPostingRepository = jobPostingRepository;
	}

	@Override
	public String postJob(JobPostingDTO jobPostingDTO) {
		Job_Posting job_Posting = new Job_Posting();
		
		job_Posting.setCompanyName(jobPostingDTO.getCompanyName());
		job_Posting.setAboutCompany(jobPostingDTO.getAboutCompany());
		job_Posting.setApplicationDeadline(jobPostingDTO.getApplicationDeadline());
		job_Posting.setCity(job_Posting.getCity());
		job_Posting.setCountry(jobPostingDTO.getCountry());
		job_Posting.setDepartment(jobPostingDTO.getDepartment());
		job_Posting.setIndustry(jobPostingDTO.getIndustry());
		job_Posting.setJobDescription(jobPostingDTO.getJobDescription());
		job_Posting.setJobType(jobPostingDTO.getJobType());
		job_Posting.setLocation(jobPostingDTO.getLocation());
		job_Posting.setMaxExperience(jobPostingDTO.getMaxExperience());
		job_Posting.setMinExperience(jobPostingDTO.getMinExperience());
		job_Posting.setMaxSalary(jobPostingDTO.getMaxSalary());
		job_Posting.setMinSalary(jobPostingDTO.getMinSalary());
		job_Posting.setPostedDate(jobPostingDTO.getPostedDate());
		job_Posting.setQualifications(jobPostingDTO.getQualifications());
		job_Posting.setRequiredSkills(jobPostingDTO.getRequiredSkills());
		job_Posting.setRequirements(jobPostingDTO.getRequirements());
		job_Posting.setResponsibilities(jobPostingDTO.getResponsibilities());
		job_Posting.setSalaryCurrency(jobPostingDTO.getSalaryCurrency());
		job_Posting.setState(jobPostingDTO.getState());
		job_Posting.setStatus(jobPostingDTO.getStatus());
		job_Posting.setTitle(jobPostingDTO.getTitle());
		job_Posting.setUpdatedAt(jobPostingDTO.getUpdatedAt());
		job_Posting.setVacancies(jobPostingDTO.getVacancies());
		job_Posting.setWorkMode(jobPostingDTO.getWorkMode());
		return null;
	}

	@Override
	public String deleteJob(int id) {

		return null;
	}

	@Override
	public String updateJOb(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public JobPostingDTO getJob(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public JobPostingDTO getAllJobs() {
		// TODO Auto-generated method stub
		return null;
	}

}
