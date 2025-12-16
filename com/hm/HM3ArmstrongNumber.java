package com.hm;
import java.util.Scanner;
public class HM3ArmstrongNumber {
	

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        int originalNumber = num;
	        int digits = 0;
	        int temp = num;
	        double sum = 0;

	        // Count number of digits
	        while (temp != 0) {
	            digits++;
	            temp /= 10;
	        }

	        temp = num;

	        // Calculate Armstrong sum
	        while (temp != 0) {
	            int digit = temp % 10;
	            sum += Math.pow(digit, digits);
	            temp /= 10;
	        }

	        if (sum == originalNumber) {
	            System.out.println(originalNumber + " is an Armstrong Number.");
	        } else {
	            System.out.println(originalNumber + " is NOT an Armstrong Number.");
	        }

	        sc.close();
	    }
	}


