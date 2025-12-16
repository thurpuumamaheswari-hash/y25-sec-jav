package com.hm;
import java.util.Scanner;


	
		

		// Custom Exception for Invalid Marks
		class InvalidMarksException extends Exception {
		    public InvalidMarksException(String message) {
		        super(message);
		    }
		}

		class Student {
		    private String name;
		    private int marks;

		    public Student(String name, int marks) throws InvalidMarksException {
		        this.name = name;
		        setMarks(marks); // Validate marks
		    }

		    // Setter with validation
		    public void setMarks(int marks) throws InvalidMarksException {
		        if (marks < 0 || marks > 100) {
		            throw new InvalidMarksException("Marks must be between 0 and 100");
		        }
		        this.marks = marks;
		    }

		    public int getMarks() {
		        return marks;
		    }

		    public String getName() {
		        return name;
		    }

		    // Method to check result
		    public String getResult() {
		        if (marks >= 60) {
		            return "Pass";
		        } else {
		            return "Fail";
		        }
		    }

		    // Grade method
		    public String getGrade() {
		        if (marks >= 90) return "A+";
		        if (marks >= 80) return "A";
		        if (marks >= 70) return "B+";
		        if (marks >= 60) return "B";
		        return "C";
		    }
		}
		public class HM9studentresults {
		
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        try {
		            System.out.print("Enter Student Name: ");
		            String name = sc.nextLine();

		            System.out.print("Enter Marks (0-100): ");
		            int marks = sc.nextInt();

		            Student student = new Student(name, marks);

		            System.out.println("\nStudent: " + student.getName());
		            System.out.println("Marks  : " + student.getMarks());
		            System.out.println("Result : " + student.getResult());
		            System.out.println("Grade  : " + student.getGrade());

		        } catch (InvalidMarksException e) {
		            System.out.println("Error: " + e.getMessage());
		        } catch (Exception e) {
		            System.out.println("Error: Invalid input");
		        } finally {
		            sc.close();
		        }
		    }
		}
