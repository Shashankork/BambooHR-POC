package com.example.bamboohr_poc.dto;

import lombok.Data;

@Data
public class TimeTrackingDto {

    private String trackingId;
    private String employeeId;
    private String date;
    private double hoursWorked;
	
}
