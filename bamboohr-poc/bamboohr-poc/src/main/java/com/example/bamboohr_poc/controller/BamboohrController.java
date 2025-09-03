package com.example.bamboohr_poc.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bamboohr_poc.dto.CandidateDto;
import com.example.bamboohr_poc.dto.EmployeeDto;
import com.example.bamboohr_poc.service.BamboohrService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/bamboohr")
@RequiredArgsConstructor
public class BamboohrController {

	
	 private final BamboohrService bamboohrService;

	    // 1. Add Employee
	    @PostMapping("/employees")
	    public String createEmployee(@RequestBody EmployeeDto dto) {
	        return bamboohrService.createEmployee(dto);
	    }

	    // 2. Update Employee
	    @PostMapping("/employees/{id}")
	    public void updateEmployee(@PathVariable int id, @RequestBody Map<String, Object> fields) {
	        bamboohrService.updateEmployee(id, fields);
	    }

	    // 3. Get Employee by ID
	    @GetMapping("/employees/{id}")
	    public String getEmployee(@PathVariable int id) {
	        return bamboohrService.getEmployee(id);
	    }

	    // 4. Get Custom Report by ID
	    @GetMapping("/reports/{reportId}")
	    public String getCustomReport(@PathVariable String reportId) {
	        return bamboohrService.getCustomReport(reportId);
	    }

	    // 5. Get Applications (ATS)
	    @GetMapping("/ats/applications")
	    public String getApplications() {
	        return bamboohrService.getApplications();
	    }

	    // 6. Add Candidate
	    @PostMapping("/ats/candidate")
	    public String addCandidate(@RequestBody CandidateDto dto) {
	        return bamboohrService.addCandidate(dto);
	    }

	    // 7. Update Candidate Status
	    @PostMapping("/ats/applications/{applicationId}/status")
	    public void updateCandidateStatus(@PathVariable String applicationId,
	                                      @RequestParam String status) {
	        bamboohrService.updateCandidateStatus(applicationId, status);
	    }
	
}





