package com.example.convert;

import java.time.format.DateTimeFormatter;

import com.example.dto.EmployeeDto;
import com.example.dto.RegisterDto;
import com.example.dto.StreamFileDto;
import com.example.entity.Employee;
import com.example.entity.EmployeeId;
import com.example.entity.Register;
import com.example.entity.StreamFile;

import jakarta.enterprise.context.Dependent;

@Dependent
public class Convert {

    public Employee employeeDtoToEntity(EmployeeDto dto) {
        Employee employee = new Employee();

        EmployeeId id = new EmployeeId(); 
        id .setStoreId(dto.getStoreId());
        id.setEmployeeId(dto.getEmployeeId());
        employee.setId(id);

        if (dto.getName() != null) {
            employee.setName(dto.getName());
        }

        return employee;
    }

    public EmployeeDto employeeEntitiyToDto(Employee employee) {
        EmployeeDto dto = new EmployeeDto();

        dto.setStoreId(employee.getId().getStoreId());
        
        dto.setEmployeeId(employee.getId().getEmployeeId());

        if (employee.getName() != null) {
            dto.setName(employee.getName());
        }

        return dto;
    }

    public Register registerDtoToEntity(RegisterDto dto) {
        Register register = new Register();

        register.setId(dto.getId());

        if (dto.getEmployee() != null) {
            register.setEmployee(employeeDtoToEntity(dto.getEmployee()));
        }

        return register;
    }

    public RegisterDto registerEntityToDto(Register register) {
        RegisterDto dto = new RegisterDto();

        dto.setId(register.getId());

        if (register.getRegistTimestamp() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
            String str = register.getRegistTimestamp().format(formatter);
            dto.setRegistTimestamp(str);
        }

        if (register.getEmployee() != null) {
            dto.setEmployee(employeeEntitiyToDto(register.getEmployee()));
        }

        return dto;
    }

    public StreamFile streamFileDtoToEntity(StreamFileDto dto) {
        StreamFile file = new StreamFile();
        file.setId(dto.getId());
        if (dto.getFilename() != null) {
            file.setFilename(dto.getFilename());
        }

        if (dto.getVersion() != null) {
            file.setVersion(dto.getVersion());
        }

        return file;
    }

    public StreamFileDto streamFileEntityToDto(StreamFile file) {
        StreamFileDto dto = new StreamFileDto();
        dto.setId(file.getId());
        if (file.getFilename() != null) {
            dto.setFilename(file.getFilename());
        }
        if (file.getVersion() != null) {
            dto.setVersion(file.getVersion());
        }
        
        return dto;
    }
    
}
