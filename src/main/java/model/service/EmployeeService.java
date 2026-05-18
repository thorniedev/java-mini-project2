package model.service;

import exception.EmployeeException;
import model.dto.EmployeeRequest;
import model.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService
{
    // CRUD
    EmployeeResponse createEmployee(EmployeeRequest request) throws EmployeeException;

    List<EmployeeResponse> getAllEmployee() throws EmployeeException;

    EmployeeResponse getEmployeeById(Long id) throws EmployeeException;

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request) throws EmployeeException;

    void deleteEmployee(Long id) throws EmployeeException;
}
