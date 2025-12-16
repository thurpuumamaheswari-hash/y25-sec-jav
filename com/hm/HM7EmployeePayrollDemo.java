package com.hm;
import java.util.Scanner;


  
	
	class Employee {
	    // Attributes
	    private int empId;
	    private String name;
	    private double salary;

	    // Constructor
	    public Employee(int empId, String name, double salary) {
	        this.empId = empId;
	        this.name = name;
	        this.salary = salary;
	    }

	    // Method to calculate net salary after deductions
	    public double calculateNetSalary() {
	        double tax = 0.1 * salary;       // 10% tax
	        double providentFund = 0.05 * salary; // 5% PF
	        return salary - (tax + providentFund);
	    }

	    // Method to display employee details
	    public void displayDetails() {
	        System.out.println("\nEmployee Details:");
	        System.out.println("ID         : " + empId);
	        System.out.println("Name       : " + name);
	        System.out.println("Salary     : " + salary);
	        System.out.println("Net Salary : " + calculateNetSalary());
	    }
	}
	public class HM7EmployeePayrollDemo 
	{
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Employee ID: ");
	        int empId = sc.nextInt();
	        sc.nextLine(); // Consume newline

	        System.out.print("Enter Employee Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Employee Salary: ");
	        double salary = sc.nextDouble();

	        // Create Employee object
	        Employee emp = new Employee(empId, name, salary);

	        // Display details
	        emp.displayDetails();

	        sc.close();
	    }
	}


