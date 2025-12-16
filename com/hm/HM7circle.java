package com.hm;
import java.util.Scanner;


	
		

		class Circle {
		    private double radius;

		    // Constructor
		    public Circle(double radius) {
		        this.radius = radius;
		    }

		    // Method to calculate area
		    public double area() {
		        return Math.PI * radius * radius;
		    }

		    // Method to calculate circumference
		    public double circumference() {
		        return 2 * Math.PI * radius;
		    }
		}
		public class HM7circle {
		
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter radius of the circle: ");
		        double radius = sc.nextDouble();

		        Circle circle = new Circle(radius);

		        System.out.println("\nArea of circle: " + circle.area());
		        System.out.println("Circumference of circle: " + circle.circumference());

		        sc.close();
		    }
		}