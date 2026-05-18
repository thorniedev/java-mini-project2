package model.mapper;

import model.domain.Employee;
import model.dto.EmployeeRequest;
import model.dto.EmployeeResponse;


public class EmployeeMapper
{
    // Request to Entity
    public Employee fromEmployeeRequestToEntity(EmployeeRequest request){

        return new Employee(
                request.firstName(),
                request.lastName(),
                Double.parseDouble(request.salary()),
                request.hireData()
        );
    }

    // Entity -> Response
    public EmployeeResponse fromEntityToEmployeeResponse(Employee employee) {

        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getSalary(),
                employee.getHireDate()
        );
    }

    // Update Existing Entity
    public void updateEmployeeFromRequest(
            Employee employee,
            EmployeeRequest request
    ) {

        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setSalary(Double.parseDouble(request.salary()));
        employee.setHireDate(request.hireData());
    }
}
