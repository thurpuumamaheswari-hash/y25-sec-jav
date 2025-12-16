package com.hm;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class HM10sortstudent {

	public static void main(String[] args) {
		
	
		        Scanner sc = new Scanner(System.in);

		        TreeMap<String, Integer> studentMarks = new TreeMap<>();

		        System.out.print("Enter number of students: ");
		        int n = sc.nextInt();
		        sc.nextLine(); // Consume newline

		        for (int i = 0; i < n; i++) {
		            System.out.print("Enter Student Name: ");
		            String name = sc.nextLine();

		            System.out.print("Enter Marks: ");
		            int marks = sc.nextInt();
		            sc.nextLine(); // Consume newline

		            studentMarks.put(name, marks);
		        }

		        System.out.println("\nStudents sorted by name (TreeMap automatically sorts keys):");
		        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
		            System.out.println("Name: " + entry.getKey() + ", Marks: " + entry.getValue());
		        }

		        sc.close();
		    }
		}
