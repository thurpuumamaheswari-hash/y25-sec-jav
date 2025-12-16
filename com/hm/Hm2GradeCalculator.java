package com.hm;
import java.util.Scanner;
public class Hm2GradeCalculator {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        int subjects;
		        double total = 0;

		        System.out.print("Enter number of subjects: ");
		        subjects = sc.nextInt();

		        for (int i = 1; i <= subjects; i++) {
		            System.out.print("Enter marks for subject " + i + ": ");
		            double marks = sc.nextDouble();
		            total += marks;
		        }

		        double percentage = total / subjects;

		        System.out.println("\nTotal Marks: " + total);
		        System.out.println("Percentage: " + percentage + "%");

		        // Grade Calculation
		        if (percentage >= 90) {
		            System.out.println("Grade: A");
		        } else if (percentage >= 80) {
		            System.out.println("Grade: B");
		        } else if (percentage >= 70) {
		            System.out.println("Grade: C");
		        } else if (percentage >= 60) {
		            System.out.println("Grade: D");
		        } else {
		            System.out.println("Grade: F");
		        }

		        sc.close();
		    }
		}
