import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Save all employees to a text file
    private static void saveToFile(ArrayList<Employee> employeeList) {
        try {
            FileWriter writer = new FileWriter("employees.txt");
            for (Employee emp : employeeList) {
                writer.write(emp.name + "," + 
                             emp.age + "," + 
                             emp.salary + "," + 
                             emp.isEmployed + "\n");
            }
            writer.close();
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load employees from file on startup
    private static void loadFromFile(ArrayList<Employee> employeeList) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0];
                int age = Integer.parseInt(parts[1]);
                double salary = Double.parseDouble(parts[2]);
                boolean isEmployed = Boolean.parseBoolean(parts[3]);
                employeeList.add(new Employee(name, age, salary, isEmployed));
            }
            reader.close();
            System.out.println("Data loaded from file.");
        } catch (IOException e) {
            System.out.println("No saved data found. Starting fresh.");
        }
    }

    public static void main(String[] args) {

        ArrayList<Employee> employeeList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Load saved data on startup
        loadFromFile(employeeList);

        boolean running = true;

        while (running) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. List All Employees");
            System.out.println("2. Add New Employee");
            System.out.println("3. Calculate Total Payroll");
            System.out.println("4. Give Raise to Employee");
            System.out.println("5. Save and Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number between 1-5.");
                scanner.nextLine();
                continue;
            }

            if (choice == 1) {
                System.out.println("\n=== All Employees ===");
                for (Employee emp : employeeList) {
                    System.out.println(emp);
                }

            } else if (choice == 2) {
                try {
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();

                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();

                    employeeList.add(new Employee(name, age, salary, true));
                    System.out.println("Employee added successfully!");

                } catch (Exception e) {
                    System.out.println("Invalid input! Employee not added.");
                    scanner.nextLine();
                }

            } else if (choice == 3) {
                double totalPayroll = 0;
                for (Employee emp : employeeList) {
                    if (emp.isEmployed) {
                        totalPayroll = totalPayroll + emp.salary;
                    }
                }
                System.out.println("Total Payroll: " + totalPayroll);

            } else if (choice == 4) {
                System.out.print("Enter employee name to give raise: ");
                String name = scanner.nextLine();
                boolean found = false;

                for (Employee emp : employeeList) {
                    if (emp.name.equals(name)) {
                        System.out.print("Enter raise amount: ");
                        try {
                            double amount = scanner.nextDouble();
                            scanner.nextLine();
                            emp.giveRaise(amount);
                        } catch (Exception e) {
                            System.out.println("Invalid raise amount!");
                            scanner.nextLine();
                        }
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Employee not found!");
                }

            } else if (choice == 5) {
                saveToFile(employeeList);
                System.out.println("Goodbye!");
                running = false;

            } else {
                System.out.println("Invalid choice. Please enter 1-5.");
            }
        }

        scanner.close();
    }
}