

import java.util.*;

class EmployeeService {
    private ArrayList<Employee> empList = new ArrayList<>();

    // Add Employee
    public void addEmployee(Employee emp) {
        empList.add(emp);
    }

    // Display All
    public void displayAll() {
        if (empList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee e : empList) {
            e.display();
        }
    }

    // Search by ID (Method Overloading)
    public void searchEmployee(int id) {
        boolean found = false;
        for (Employee e : empList) {
            if (e.id == id) {
                e.display();
                found = true;
            }
        }
        if (!found) System.out.println("Employee not found.");
    }

    // Search by Name (Method Overloading)
    public void searchEmployee(String name) {
        boolean found = false;
        for (Employee e : empList) {
            if (e.name.equalsIgnoreCase(name)) {
                e.display();
                found = true;
            }
        }
        if (!found) System.out.println("Employee not found.");
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        boolean removed = empList.removeIf(e -> e.id == id);
        if (removed)
            System.out.println("Employee deleted.");
        else
            System.out.println("Employee not found.");
    }

    // Update Employee (Edit Details)
public void updateEmployee(int id) {
    Scanner sc = new Scanner(System.in);

    for (Employee e : empList) {
        if (e.id == id) {
            System.out.println("Employee found!");
            e.display();

            System.out.println("\nWhat do you want to update?");
            System.out.println("1. Name");
            System.out.println("2. ID");
            System.out.println("3. Salary");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter new name: ");
                    e.name = sc.nextLine();
                    System.out.println("Name updated.");
                    break;

                case 2:
                    System.out.print("Enter new ID: ");
                    e.id = sc.nextInt();
                    System.out.println("ID updated.");
                    break;

                case 3:
                    System.out.print("Enter new salary: ");
                    e.salary = sc.nextDouble();
                    System.out.println("Salary updated.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            return;
        }
    }
    System.out.println("Employee not found.");
}
}