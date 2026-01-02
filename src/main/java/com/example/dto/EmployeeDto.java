package com.example.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDto {

    private int storeId;

    private int employeeId;

    private String name;

    public EmployeeDto() {}

    public EmployeeDto(int storeId) {
        this.storeId = storeId;
    }
    
}
