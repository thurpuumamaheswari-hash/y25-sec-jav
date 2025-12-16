package com.hm;
import java.util.Scanner;
public class Hm1AverageCalculator {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);
		        double sum = 0;
		        double number;

		        System.out.println("Enter 5 numbers to calculate the average:");

		        for (int i = 1; i <= 5; i++) {
		            System.out.print("Number " + i + ": ");
		            number = sc.nextDouble();
		            sum += number;
		        }

		        double average = sum / 5;
		        System.out.println("The average of the entered numbers is: " + average);

		        sc.close();
		    }
		}
