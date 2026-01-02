package com.example.service;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.convert.Convert;
import com.example.dto.EmployeeDto;
import com.example.dto.RegisterDto;
import com.example.dto.StreamFileDto;
import com.example.entity.Employee;
import com.example.entity.Register;
import com.example.entity.StreamFile;
import com.example.repostory.Repository;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@RequestScoped
@Transactional
public class Service {

    @Inject
    private Repository repo;

    @Inject 
    private Convert convert;

    public List<RegisterDto> getAllList() {
        List<Register> list = repo.getAllList();
        List<RegisterDto> result = new ArrayList<>();
        for (Register register : list) {
            result.add(convert.registerEntityToDto(register));
        }
        return result;
    }

    public void addRegister(RegisterDto dto) {
        Register register = convert.registerDtoToEntity(dto);
        register.setRegistTimestamp(LocalDateTime.now());
        repo.addRegister(register);
    }

    public List<EmployeeDto> getStoreList() {
        return repo.getStoreList();
    }
    
    public List<EmployeeDto> getEmployeeList() {
        List<Employee> list = repo.getEmployeeList();
        List<EmployeeDto> result = new ArrayList<>();
        for (Employee employee : list) {
            result.add(convert.employeeEntitiyToDto(employee));
        }
        return result;
    }

    public List<EmployeeDto> getEmployeeByStoreId(int storeId) {
        List<Employee> list = repo.getEmployeeByStoreId(storeId);
        List<EmployeeDto> result = new ArrayList<>();
        for (Employee employee : list) {
            result.add(convert.employeeEntitiyToDto(employee));
        }
        return result;
    }

    public void deleteEmployee(EmployeeDto dto) {
        repo.deleteEmployee(convert.employeeDtoToEntity(dto));
    }

    public List<StreamFileDto> getFileList() {
        List<StreamFileDto> dtoList = new ArrayList<>();
        List<StreamFile> fileList = repo.getFileList();
        for(StreamFile file : fileList) {
            dtoList.add(convert.streamFileEntityToDto(file));
        }
        return dtoList;
    }

    public void uplodFile(String filename, BigDecimal version, InputStream input) {
        repo.uplodFile(filename, version, input);
    }

    public InputStream downloadFile(int id) {
        return repo.downloadFile(id);
    }
}
