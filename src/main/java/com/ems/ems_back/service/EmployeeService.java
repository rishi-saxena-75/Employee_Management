package com.ems.ems_back.service;

import com.ems.ems_back.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long employeeId);

    List<EmployeeDto> getAllEmployees();

    EmployeeDto updateEmployee(Long employeeId , EmployeeDto updateEmployee);
    EmployeeDto deleteEmployee(Long employeeId);
}
