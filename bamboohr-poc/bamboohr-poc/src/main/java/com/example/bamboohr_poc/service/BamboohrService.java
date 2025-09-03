package com.example.bamboohr_poc.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.bamboohr_poc.config.BamboohrConfig;
import com.example.bamboohr_poc.dto.CandidateDto;
import com.example.bamboohr_poc.dto.EmployeeDto;

import lombok.RequiredArgsConstructor;

import java.util.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

@Service
@RequiredArgsConstructor
public class BamboohrService {
	 private final RestTemplate restTemplate;
	    private final BamboohrConfig bamboohrConfig;

	    // ✅ Always use gateway.php endpoint
	    private String baseUrl() {
	        return "https://api.bamboohr.com/api/gateway.php/" 
	                + bamboohrConfig.getDomain() + "/v1";
	    }

	    private HttpHeaders defaultHeaders() {
	        HttpHeaders headers = new HttpHeaders();
	        headers.setBasicAuth(bamboohrConfig.getApiKey(), "x");
	        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));
	        return headers;
	    }

	    // 1. ✅ Add Employee (form-urlencoded required by BambooHR)
	    public String createEmployee(EmployeeDto employee) {
	        String url = baseUrl() + "/employees/";

	        HttpHeaders headers = defaultHeaders();
	        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

	        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
	        formData.add("firstName", employee.getFirstName());
	        formData.add("lastName", employee.getLastName());
	        if (employee.getJobTitle() != null) formData.add("jobTitle", employee.getJobTitle());
	        if (employee.getWorkEmail() != null) formData.add("workEmail", employee.getWorkEmail());
	        if (employee.getWorkPhone() != null) formData.add("mobilePhone", employee.getWorkPhone());
	        if (employee.getStatus() != null) formData.add("status", employee.getStatus());

	        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);

	        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
	        return response.getBody();
	    }

	    // 2. Update Employee (POST with form fields)
	    public void updateEmployee(int employeeId, Map<String, String> fields) {
	        String url = baseUrl() + "/employees/" + employeeId;

	        HttpHeaders headers = defaultHeaders();
	        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

	        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
	        formData.setAll(fields);

	        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);
	        restTemplate.postForEntity(url, request, String.class);
	    }

	    // 3. Get Employee by ID
	    public String getEmployee(int employeeId) {
	        String url = baseUrl() + "/employees/" + employeeId;
	        HttpEntity<Void> request = new HttpEntity<>(defaultHeaders());
	        return restTemplate.exchange(url, HttpMethod.GET, request, String.class).getBody();
	    }

	    // 4. Get Custom Report by ID
	    public String getCustomReport(String reportId) {
	        String url = baseUrl() + "/reports/custom/" + reportId;
	        HttpEntity<Void> request = new HttpEntity<>(defaultHeaders());
	        return restTemplate.exchange(url, HttpMethod.GET, request, String.class).getBody();
	    }

	    // 5. Application Tracking - Get Applications
	    public String getApplications() {
	        String url = baseUrl() + "/applicant_tracking/applications";
	        HttpEntity<Void> request = new HttpEntity<>(defaultHeaders());
	        return restTemplate.exchange(url, HttpMethod.GET, request, String.class).getBody();
	    }

	    // 6. Application Tracking - Add New Candidate
	    public String addCandidate(CandidateDto candidate) {
	        String url = baseUrl() + "/applicant_tracking/application";
	        HttpEntity<CandidateDto> request = new HttpEntity<>(candidate, defaultHeaders());
	        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
	        return response.getBody();
	    }

	    // 7. Application Tracking - Update Status
	    public void updateCandidateStatus(String applicationId, String status) {
	        String url = baseUrl() + "/applicant_tracking/applications/" + applicationId + "/status";
	        HttpEntity<Map<String, String>> request = new HttpEntity<>(Map.of("status", status), defaultHeaders());
	        restTemplate.postForEntity(url, request, String.class);
	    }
}
