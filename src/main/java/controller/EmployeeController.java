package controller;

import exception.EmployeeException;
import model.dto.EmployeeRequest;
import model.dto.EmployeeResponse;
import model.service.EmployeeService;
import view.EmployeeView;

import java.util.List;

public class EmployeeController
{
    private final EmployeeService service;
    private final EmployeeView view;

    public EmployeeController(EmployeeView view, EmployeeService service){
        this.view = view;
        this.service = service;
    }

    public void create() {
        try {
            EmployeeRequest request =
                    view.employeeRequest();

            EmployeeResponse response =
                    service.createEmployee(request);

            view.showMessage("Employee created successfully!");
            view.displayEmployee(response, "Created Employee");

        } catch (EmployeeException | NumberFormatException e) {
            view.showError(e.getMessage());
        }
    }

    public void update(){
        try {
            Long id = view.inputId();
            EmployeeRequest request = view.employeeRequest();
            EmployeeResponse response = service.updateEmployee(id, request);

            view.showMessage("Employee updated successfully!");

            view.displayEmployee(
                    response,
                    "Updated Employee!"
            );
        } catch (EmployeeException | NumberFormatException e) {
            view.showError(e.getMessage());
        }
    }

    public void getAll(){
        try {
            List<EmployeeResponse> responseList = service.getAllEmployee();

            if (responseList.isEmpty()) {
                view.showMessage("No employees found.");
                return;
            }

            view.displayEmployees(responseList);

        } catch (EmployeeException e) {
            view.showError(e.getMessage());
        }
    }

    public void getById(){
        try {
            Long id = view.inputId();

            EmployeeResponse response = service.getEmployeeById(id);

            view.displayEmployee(response, "Employee Information");

        } catch (EmployeeException e) {
            view.showError(e.getMessage());
        }
    }

    public void delete() {
        try {
            Long id = view.inputId();
            service.deleteEmployee(id);
            view.showMessage("Employee deleted successfully!");
        } catch (EmployeeException e) {
            view.showError(e.getMessage());
        }
    }

    public void start() {
        boolean running = true;
        while (running) {
            int option = view.showMenuAndGetOption();
            switch (option) {
                case 1 -> create();
                case 2 -> update();
                case 3 -> getAll();
                case 4 -> getById();
                case 5 -> delete();
                case 0 -> {
                    view.showMessage("Goodbye!");
                    running = false;
                }
                default -> view.showError("Invalid option!!");
            }
        }
    }
}
