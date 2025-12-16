package com.hm;
import java.util.Scanner;


	
		

		class Rectangle {
		    // Attributes
		    private double length;
		    private double width;

		    // Constructor
		    public Rectangle(double length, double width) {
		        this.length = length;
		        this.width = width;
		    }

		    // Method to calculate area
		    public double area() {
		        return length * width;
		    }

		    // Method to calculate perimeter
		    public double perimeter() {
		        return 2 * (length + width);
		    }
		}
		public class HM7Rectangle {
		
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter length of rectangle: ");
		        double length = sc.nextDouble();

		        System.out.print("Enter width of rectangle: ");
		        double width = sc.nextDouble();

		        // Create Rectangle object
		        Rectangle rect = new Rectangle(length, width);

		        // Display area and perimeter
		        System.out.println("\nArea of rectangle: " + rect.area());
		        System.out.println("Perimeter of rectangle: " + rect.perimeter());

		        sc.close();
		    }
		}
