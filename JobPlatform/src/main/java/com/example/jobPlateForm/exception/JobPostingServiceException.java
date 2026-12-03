package com.example.jobPlateForm.exception;

import org.springframework.http.HttpStatus;

public class JobPostingServiceException extends RuntimeException {

	private String message;
	private HttpStatus httpStatus;
	
	public String getMesaage() {
		return message;
	}
	
	public HttpStatus getHttpStatus() {
		return httpStatus;
		
	}
	
	public JobPostingServiceException(String mesaage, HttpStatus httpStatus) {
		this.message = mesaage;
		this.httpStatus = httpStatus;
	}
}
