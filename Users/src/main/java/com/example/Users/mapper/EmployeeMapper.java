package com.example.Users.mapper;

import com.example.Users.dto.EmployeeDto;
import com.example.Users.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToEmployeeDto(Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirst_name(),
                employee.getLast_name(),
                employee.getEmail()
        );
    }
    public  static Employee mapToEmployee(EmployeeDto employeeDto){
        return  new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
