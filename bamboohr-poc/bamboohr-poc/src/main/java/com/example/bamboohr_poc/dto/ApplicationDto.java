package com.example.bamboohr_poc.dto;

import lombok.Data;

@Data
public class ApplicationDto {

	
	   private String applicationId;
	    private String candidateId;
	    private String jobId;
	    private String status;      // Applied, Interview, Hired, Rejected
	    private String appliedDate;
	
}
