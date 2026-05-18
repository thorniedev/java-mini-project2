package view;

import model.dto.EmployeeRequest;
import model.dto.EmployeeResponse;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeView
{

    private final Scanner scanner = new Scanner(System.in);

    // Create
    public EmployeeRequest employeeRequest() {
        System.out.println("=======[[ Employee Management ]]===========");
        String firstName = getStringInput(scanner, "[+] Input First Name:");
        String lastName = getStringInput(scanner, "[+] Input Last Name:");
        String salary = String.valueOf(getDoubleInput(scanner, "[+] Input Last Salary:"));
        LocalDate hireDate = LocalDate.parse(String.valueOf(getDateTimeInput (scanner, "[+] Input Hire Date (yyyy-mm-dd):")));

        return new EmployeeRequest(
                firstName,
                lastName,
                salary,
                hireDate
        );
    }

    // Update
    public EmployeeRequest updateEmployeeRequest() {
        System.out.println("=======[[ Update Employee ]]===========");
        String firstName =
                getStringInput(scanner, "[+] Input First Name:");

        String lastName =
                getStringInput(scanner, "[+] Input Last Name:");

        String salary =
                String.valueOf(
                        getDoubleInput(
                                scanner,
                                "[+] Input Salary:"
                        )
                );

        LocalDate hireDate =
                getDateTimeInput(
                        scanner,
                        "[+] Input Hire Date (yyyy-mm-dd):"
                );

        return new EmployeeRequest(
                firstName,
                lastName,
                salary,
                hireDate
        );
    }

//    public Long inputId(){
//        while (true) {
//            System.out.print("[+] Input ID:");
//            try {
//                long id = Long.parseLong(scanner.nextLine());
//            } catch (NumberFormatException e) {
//                System.out.println("Invalid ID format. Please input number");
//            }
//        }
//    }

    public Long inputId() {
        while (true) {
            System.out.print("[+] Input ID: ");
            try {
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID format. Please input number.");
            }
        }
    }

    private Long getLongInput(Scanner sc, String context) {

        while (true) {

            System.out.println(context);

            String input = sc.nextLine();

            if (input.isBlank()) {
                System.out.println("Input cannot be blank.");
                continue;
            }

            try {
                return Long.parseLong(input);

            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    private String getStringInput(Scanner sc, String context){
        while (true){
            System.out.print(context);
            String input = sc.nextLine();

            if (input.isBlank() || !input.matches("[A-Za-z]{2,}")) {
                System.out.println("invalid Input. Try again.");
            } else {
                return input;
            }
        }
    }

    private Double getDoubleInput(Scanner sc, String context) {

        while (true) {
            System.out.print(context);
            String input = sc.nextLine();

            try {
                double value = Double.parseDouble(input);
                if (value <= 0) {
                    System.out.println("Salary must be greater than 0.");
                    continue;
                }
                return value;

            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }

        }
    }

    private LocalDate getDateTimeInput(Scanner sc, String context) {
        while (true) {
            System.out.print(context);
            String input = sc.nextLine();

            if (!input.matches("\\d{4}-\\d{2}-\\d{2}")) {
                System.out.println("Invalid format. Use yyyy-mm-dd");
            } else {
                LocalDate result = LocalDate.parse(input);
                if (result.isAfter(LocalDate.now())) {
                    System.out.println("Invalid Date....");
                } else {
                    return result;
                }
            }
        }
    }

    public void displayEmployee(EmployeeResponse response, String context) {

        Table table = new Table(
                5,
                BorderStyle.CLASSIC
        );

        table.addCell("Employee Information", 5);

        table.addCell("ID");
        table.addCell("First Name");
        table.addCell("Last Name");
        table.addCell("Salary");
        table.addCell("Hire Date");

        table.addCell(response.id().toString());
        table.addCell(response.firstName());
        table.addCell(response.lastName());
        table.addCell(response.salary().toString());
        table.addCell(response.hireData().toString());

        System.out.println(table.render());

    }

    public void displayEmployees(List<EmployeeResponse> responses){
        Table table = new Table(
                5, BorderStyle.CLASSIC, ShownBorders.ALL
        );

        String[] columns = {
                "ID", "First Name", "lastName", "Salary", "hire Date"
        };

        for (String column: columns) {
            table.addCell(column);
        }

        responses.forEach(
                user->{
                    table.addCell(user.id().toString());
                    table.addCell(user.firstName());
                    table.addCell(user.lastName());
                    table.addCell(user.salary().toString());
                    table.addCell(user.hireData().toString());
                }
        );
        System.out.println(table.render());
    }

    public int showMenuAndGetOption() {
        while (true) {
            System.out.println("""
                >>>>>>>>>>>>>[ Employee Management ] <<<<<<<<<<<<<<
                1. >Create Employee
                2. >Update Employee
                3. >Get All Employees
                4. >Get Employee By ID
                5. >Delete Employee
                0. >Exit
                """);

            System.out.println("Choose an Option(1 -> 5): ");

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                showError("Invalid option. Please input number.");
            }
        }
    }

    public void showMessage(String message) {
        System.out.println("[SUCCESS] " + message);
    }

    public void showError(String message) {
        System.out.println("[ERROR] " + message);
    }

}
