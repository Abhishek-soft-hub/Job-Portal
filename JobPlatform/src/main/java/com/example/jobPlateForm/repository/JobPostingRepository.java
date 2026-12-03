package com.example.jobPlateForm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.jobPlateForm.entity.Job_Posting;
@Repository
public interface JobPostingRepository extends JpaRepository<Job_Posting, Integer> {
	
}
