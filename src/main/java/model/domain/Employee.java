package model.domain;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class Employee
{
    private static Long nextId = 1L;
    @NonNull
    private Long id;
    private String firstName;
    private String lastName;
    private Double salary;
    private LocalDate hireDate;

    public Employee(String firstName, String lastName, Double salary, LocalDate hireDate) {
        this.id = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.hireDate = hireDate;
    }

}
