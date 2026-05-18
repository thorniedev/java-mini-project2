package model.dto;

import java.time.LocalDate;

public record EmployeeRequest (
        String firstName,

        String lastName,

        String salary,

        LocalDate hireData
)
{ }
