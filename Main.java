package lab6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HumanResources hr = new HumanResources();

        while (true) {
            System.out.println("\n=== XYZ Company Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Add Student");
            System.out.println("3. Update Bonus (Employees only)");
            System.out.println("4. Display All Persons");
            System.out.println("5. Display Employees Only");
            System.out.println("6. Display Students Only");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee Name: ");
                    String empName = scanner.nextLine().trim();

                    System.out.print("Enter Age: ");
                    int empAge = scanner.nextInt();

                    System.out.print("Enter Employee ID: ");
                    int empId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Role: ");
                    String empRole = scanner.nextLine().trim();

                    System.out.print("Enter Basic Salary (or 0 for default 5000): ");
                    double empSalary = scanner.nextDouble();
                    scanner.nextLine();

                    Employee employee;
                    if (empSalary > 0) {
                        employee = new Employee(empName, empAge, empId, empRole, empSalary);
                    } else {
                        employee = new Employee(empName, empAge, empId, empRole);
                    }

                    if (hr.addPerson(employee)) {
                        System.out.println("Employee added successfully!");
                    } else {
                        System.out.println("Failed to add employee.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    String stuName = scanner.nextLine().trim();

                    System.out.print("Enter Age: ");
                    int stuAge = scanner.nextInt();

                    System.out.print("Enter Student ID: ");
                    int stuId = scanner.nextInt();
                    scanner.nextLine();

                    Student student = new Student(stuName, stuAge, stuId);
                    if (hr.addPerson(student)) {
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Failed to add student.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to update bonus: ");
                    int bonusEmpId = scanner.nextInt();
                    System.out.print("Enter new bonus amount: ");
                    double bonus = scanner.nextDouble();
                    scanner.nextLine();

                    if (hr.updateBonus(bonusEmpId, bonus)) {
                        System.out.println("Bonus updated successfully!");
                    } else {
                        System.out.println("Failed to update bonus.");
                    }
                    break;

                case 4:
                    hr.displayAllPersons();
                    break;

                case 5:
                    hr.displayEmployeesOnly();
                    break;

                case 6:
                    hr.displayStudentsOnly();
                    break;

                case 7:
                    System.out.println("Exiting... Thank you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}