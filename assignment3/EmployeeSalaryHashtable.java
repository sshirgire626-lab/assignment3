package assignment3;
import java.util.Hashtable;
import java.util.Scanner;
import java.util.Enumeration;

public class EmployeeSalaryHashtable {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Hashtable<String, Double> employeeTable = new Hashtable<>();

	        System.out.print("Enter number of employees: ");
	        int n = sc.nextInt();
	        sc.nextLine(); // consume newline

	        for (int i = 0; i < n; i++) {
	            System.out.println("Enter details for employee " + (i + 1) + ":");
	            System.out.print("Name: ");
	            String name = sc.nextLine();
	            System.out.print("Salary: ");
	            double salary = sc.nextDouble();
	            sc.nextLine(); // consume newline

	            employeeTable.put(name, salary);
	        }

	        // Display all employees and salaries
	        System.out.println("\nEmployee Details:");
	        Enumeration<String> keys = employeeTable.keys();
	        while (keys.hasMoreElements()) {
	            String empName = keys.nextElement();
	            System.out.println("Name: " + empName + ", Salary: " + employeeTable.get(empName));
	        }

	        // Search for specific employee
	        System.out.print("\nEnter employee name to search: ");
	        String searchName = sc.nextLine();

	        if (employeeTable.containsKey(searchName)) {
	            System.out.println("Salary of " + searchName + " is " + employeeTable.get(searchName));
	        } else {
	            System.out.println(searchName + " not found in the employee table.");
	        }

	        sc.close();
	    }
	}



