
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Staff");
            System.out.println("2. Add Manager");
            System.out.println("3. Display All");
            System.out.println("4. Search by ID");
            System.out.println("5. Search by Name");
            // System.out.println("6. Update Salary");
            System.out.println("6. Update Employee Details");
            System.out.println("7. Delete Employee");
            System.out.println("8. Exit");

            try {
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        service.addEmployee(new Staff(id, name, salary));
                        break;

                    case 2:
                        System.out.print("Enter ID: ");
                        int mid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String mname = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double msalary = sc.nextDouble();

                        System.out.print("Enter Bonus: ");
                        double bonus = sc.nextDouble();

                        service.addEmployee(new Manager(mid, mname, msalary, bonus));
                        break;

                    case 3:
                        service.displayAll();
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int sid = sc.nextInt();
                        service.searchEmployee(sid);
                        break;

                    case 5:
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String sname = sc.nextLine();
                        service.searchEmployee(sname);
                        break;

                    case 6:
                        System.out.print("Enter ID: ");
                        int uid = sc.nextInt();
                        service.updateEmployee(uid);
                        break;
                        
                    case 7:
                        System.out.print("Enter ID: ");
                        int did = sc.nextInt();
                        service.deleteEmployee(did);
                        break;

                    case 8:
                        System.out.println("Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Try again.");
                sc.nextLine(); // clear buffer
            }
        }
    }
}