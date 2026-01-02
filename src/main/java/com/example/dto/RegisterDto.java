package com.example.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDto {

    private int id;

    private String registTimestamp;

    private EmployeeDto employee;

    public RegisterDto() {
        super();
        this.employee = new EmployeeDto();
    }
    
}
