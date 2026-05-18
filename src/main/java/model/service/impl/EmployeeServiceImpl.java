package model.service.impl;

import exception.EmployeeException;
import model.domain.Employee;
import model.dto.EmployeeRequest;
import model.dto.EmployeeResponse;
import model.mapper.EmployeeMapper;
import model.repository.EmployeeRepository;
import model.service.EmployeeService;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService
{

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = new EmployeeMapper();
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) throws EmployeeException {
        Employee employee = employeeMapper.fromEmployeeRequestToEntity(request);

        employeeRepository.save(employee);

        return employeeMapper.fromEntityToEmployeeResponse(employee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployee() throws EmployeeException {

        List<Employee> employeeList = employeeRepository.findAll();

        if (employeeList.isEmpty()) {
            throw new EmployeeException("Not data yet.!!!");
        }

        return employeeList.stream()
                .map(employeeMapper::fromEntityToEmployeeResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) throws EmployeeException {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(
                        () -> new EmployeeException("Employee Not found!!")
                );
        return  employeeMapper.fromEntityToEmployeeResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) throws EmployeeException {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee not found with ID: " + id));

        employeeMapper.updateEmployeeFromRequest(
                employee,
                request
        );

        employeeRepository.update(employee);

        return employeeMapper
                .fromEntityToEmployeeResponse(employee);
    }

    @Override
    public void deleteEmployee(Long id) throws EmployeeException {
        if (!employeeRepository.existsById(id)){
            throw new EmployeeException("Employee not found with ID: " + id);
        }
        employeeRepository.deleteById(id);
    }
}
