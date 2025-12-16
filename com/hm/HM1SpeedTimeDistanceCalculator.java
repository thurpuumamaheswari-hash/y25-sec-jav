package com.hm;
import java.util.Scanner;
public class HM1SpeedTimeDistanceCalculator {

	public static void main(String[] args) {
	
		        Scanner sc = new Scanner(System.in);
		        int choice;
		        double speed, time, distance;

		        do {
		            System.out.println("\n--- Speed-Time-Distance Calculator ---");
		            System.out.println("1. Calculate Speed (S = D / T)");
		            System.out.println("2. Calculate Time (T = D / S)");
		            System.out.println("3. Calculate Distance (D = S * T)");
		            System.out.println("0. Exit");
		            System.out.print("Enter your choice: ");
		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    System.out.print("Enter Distance (D) in km: ");
		                    distance = sc.nextDouble();
		                    System.out.print("Enter Time (T) in hours: ");
		                    time = sc.nextDouble();
		                    if (time != 0) {
		                        speed = distance / time;
		                        System.out.println("Speed = " + speed + " km/h");
		                    } else {
		                        System.out.println("Time cannot be zero!");
		                    }
		                    break;

		                case 2:
		                    System.out.print("Enter Distance (D) in km: ");
		                    distance = sc.nextDouble();
		                    System.out.print("Enter Speed (S) in km/h: ");
		                    speed = sc.nextDouble();
		                    if (speed != 0) {
		                        time = distance / speed;
		                        System.out.println("Time = " + time + " hours");
		                    } else {
		                        System.out.println("Speed cannot be zero!");
		                    }
		                    break;

		                case 3:
		                    System.out.print("Enter Speed (S) in km/h: ");
		                    speed = sc.nextDouble();
		                    System.out.print("Enter Time (T) in hours: ");
		                    time = sc.nextDouble();
		                    distance = speed * time;
		                    System.out.println("Distance = " + distance + " km");
		                    break;

		                case 0:
		                    System.out.println("Exiting...");
		                    break;

		                default:
		                    System.out.println("Invalid choice! Try again.");
		            }

		        } while (choice != 0);

		        sc.close();
		    }
		}
