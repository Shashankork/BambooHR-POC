package com.example.bamboohr_poc.dto;

import lombok.Data;

@Data
public class CandidateDto {

	 private String firstName;
	    private String lastName;
	    private String email;
	    private String phone;
	    private String jobId;      // Job the candidate is applying for
	    private String resume; 
	
	
}
