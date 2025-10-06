package com.collection_framework;

import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}

public class EmployeeManager {
    ArrayList<Employee> employeeList = new ArrayList<>();
    HashMap<Integer, Employee> employeeMap = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume the newline
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, salary);
        employeeList.add(emp);
        employeeMap.put(id, emp);

        System.out.println("Employee added successfully!");
    }

    public void displayEmployees() {
        System.out.println("Employee List:");
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    public void searchEmployeeById() {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        Employee emp = employeeMap.get(id);
        if (emp != null) {
            System.out.println(emp);
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        Employee emp = employeeMap.get(id);
        if (emp != null) {
            sc.nextLine(); // consume the newline
            System.out.print("Enter new name: ");
            String name = sc.nextLine();
            System.out.print("Enter new salary: ");
            double salary = sc.nextDouble();
            emp.name = name;
            emp.salary = salary;
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        Employee emp = employeeMap.get(id);
        if (emp != null) {
            employeeMap.remove(id);
            employeeList.remove(emp);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Employee\n2. Display Employees\n3. Search Employee by ID\n4. Update Employee\n5. Delete Employee\n6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: manager.addEmployee(); break;
                case 2: manager.displayEmployees(); break;
                case 3: manager.searchEmployeeById(); break;
                case 4: manager.updateEmployee(); break;
                case 5: manager.deleteEmployee(); break;
                case 6: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
