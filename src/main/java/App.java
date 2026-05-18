import controller.EmployeeController;
import model.dao.EmployeeDao;
import model.repository.EmployeeRepository;
import model.service.EmployeeService;
import model.service.impl.EmployeeServiceImpl;
import util.DatabaseManager;
import view.EmployeeView;

import java.util.LinkedHashMap;
import java.util.Map;

public class App
{
    static void main(String[] args) {

        // Create Table Employee
        createEmployeeTable();

        // Dao
        EmployeeDao employeeDao = new EmployeeDao();

        // Repository
        EmployeeRepository employeeRepository = new EmployeeRepository(employeeDao);

        // service
        EmployeeService service = new EmployeeServiceImpl(employeeRepository);

        // View
        EmployeeView employeeView = new EmployeeView();

        // Controller
        EmployeeController controller = new EmployeeController(
            employeeView, service
        );

        // Start Application
        controller.start();

        // Employee
        /*
        EmployeeView employeeView = new EmployeeView();
        EmployeeDao employeeDao = new EmployeeDao();
        EmployeeRepository repository = new EmployeeRepository(employeeDao);
        EmployeeService employeeService = new EmployeeServiceImpl(repository);
        EmployeeController controller = new EmployeeController(
                employeeView, employeeService
        );
        controller.start(); */
    }

    private static void createEmployeeTable() {
        Map<String, String> columns =
                new LinkedHashMap<>();

        columns.put(
                "id",
                "BIGSERIAL PRIMARY KEY"
        );

        columns.put(
                "first_name",
                "VARCHAR(100) NOT NULL"
        );

        columns.put(
                "last_name",
                "VARCHAR(100) NOT NULL"
        );

        columns.put(
                "salary",
                "DOUBLE PRECISION NOT NULL"
        );

        columns.put(
                "hire_date",
                "DATE NOT NULL"
        );

        DatabaseManager.createTables(
                "employees",
                columns
        );
    }

}
