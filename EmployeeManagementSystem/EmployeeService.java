package EmployeeManagementSystem;
import java.io.*;
import java.util.*;
public class EmployeeService {

    private Map<Integer, Employee> empMap = new HashMap<>();
               private final String FILE_NAME = "employees.dat";

    public EmployeeService() {
        loadFromFile();
    }

    // Load from file
    private void loadFromFile() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            empMap = (HashMap<Integer, Employee>) ois.readObject();
        } catch (Exception e) {
            empMap = new HashMap<>();
        }
    }

    // Save to file
    private void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(empMap);
        } catch (IOException e) {
            System.out.println("File write error!");
        }
    }

    // 1. Add Employee

    public void addEmployee(Employee emp) throws CustomException {
        if (empMap.containsKey(emp.getId()))
            throw new CustomException("Employee ID must be unique!");

        if (emp.getSalary() <= 0)
            throw new CustomException("Salary must be positive!");

        if (emp.getDepartment().isEmpty())
            throw new CustomException("Department cannot be empty!");

        empMap.put(emp.getId(), emp);
        saveToFile();
        System.out.println(" Employee Added Successfully");
    }

    // 2. Display All
    public void displayAll() {
        if (empMap.isEmpty()) {
            System.out.println("No Employees Found");
            return;
        }
        empMap.values().forEach(System.out::println);
    }

    // 3. Search by ID
    public void searchEmployee(int id) throws CustomException {
        Employee emp = empMap.get(id);
        if (emp == null)
            throw new CustomException("Employee not found!");
        System.out.println(emp);
    }

    // 4. Update Salary
    public void updateSalary(int id, double salary) throws CustomException {
        if (salary <= 0)
            throw new CustomException("Salary must be positive!");

        Employee emp = empMap.get(id);
        if (emp == null)
            throw new CustomException("Employee not found!");

        emp.setSalary(salary);
        saveToFile();
        System.out.println(" Salary Updated");
    }

    // 5. Delete Employee
    public void deleteEmployee(int id) throws CustomException {
        if (!empMap.containsKey(id))
            throw new CustomException("Employee not found!");

        empMap.remove(id);
        saveToFile();
        System.out.println(" Employee Deleted");
    }

    // 6. Display Sorted Employees (by Salary)
    public void displaySortedEmployees() {
        empMap.values().stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach(System.out::println);
    }

    // 7. Display Departments
    public void displayDepartments() {
        empMap.values().stream()
                .map(Employee::getDepartment)
                .distinct()
                .forEach(System.out::println);
    }
}


