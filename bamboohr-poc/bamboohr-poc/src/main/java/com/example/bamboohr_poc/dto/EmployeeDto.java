package com.example.bamboohr_poc.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class EmployeeDto {


    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

    @JsonProperty("jobTitle")
    private String jobTitle;

    @JsonProperty("department")
    private String department;

    @JsonProperty("status")
    private String status;   // Active, Terminated, etc.

    @JsonProperty("workEmail")
    private String workEmail;

    @JsonProperty("workPhone")
    private String workPhone;

	
	
}
