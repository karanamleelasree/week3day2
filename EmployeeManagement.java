
import java.util.HashMap;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " | Salary: " + salary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        HashMap<Integer, Employee> employees = new HashMap<>();

        // Add employees
        employees.put(101, new Employee("Ravi", 60000));
        employees.put(102, new Employee("Priya", 45000));
        employees.put(103, new Employee("Arun", 75000));

        // Display all employees
        System.out.println("Employee Details:");
        for (Integer id : employees.keySet()) {
            System.out.println(id + " " + employees.get(id));
        }

        // Search employee
        int searchId = 102;

        if (employees.containsKey(searchId)) {
            System.out.println("Employee Found: " + employees.get(searchId));
        } else {
            System.out.println("Employee Not Found");
        }

        // Update salary
        if (employees.containsKey(102)) {
            employees.get(102).salary = 55000;
        }

        // Remove employee
        employees.remove(103);

        // Display employees earning above 50000
        System.out.println("\nEmployees earning above 50000:");

        for (Integer id : employees.keySet()) {
            Employee e = employees.get(id);

            if (e.salary > 50000) {
                System.out.println(id + " " + e);
            }
        }
    }
}
