package EmployeeManagementSystem;
import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) {

        LoginService login = new LoginService();
        if (!login.login()) return;

        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Management System ---");
                    System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
                  System.out.println("6. Display Sorted Employees");
            System.out.println("7. Display Departments");
            System.out.println("8. Exit");
                      System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                           int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                            String name = sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                             System.out.print("Salary: ");
                        double sal = sc.nextDouble();
                        service.addEmployee(new Employee(id, name, dept, sal));
                        break;

                    case 2:
                        service.displayAll();
                        break;



                    case 3:
                                  System.out.print("Enter ID: ");
                          service.searchEmployee(sc.nextInt());
                          break;



                    case 4:
                            System.out.print("ID: ");
                        id = sc.nextInt();
                        System.out.print("New Salary: ");
                        sal = sc.nextDouble();
                        service.updateSalary(id, sal);
                        break;

                    case 5:
                        System.out.print("ID: ");
                               service.deleteEmployee(sc.nextInt());
                        break;



                    case 6:
                          service.displaySortedEmployees();
                        break;

                    case 7:
                        service.displayDepartments();
                        break;

                    case 8:
                        System.out.println("Exiting Program...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }
            } catch (CustomException e) {

                    System.out.println(" Error: " + e.getMessage());
            }
        }
    }
}
