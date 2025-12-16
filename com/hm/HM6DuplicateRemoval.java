package com.hm;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class HM6DuplicateRemoval {

	public static void main(String[] args) {
		
				        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter a string: ");
		        String input = sc.nextLine();

		        // Using LinkedHashSet to maintain order and remove duplicates
		        Set<Character> set = new LinkedHashSet<>();
		        for (char ch : input.toCharArray()) {
		            set.add(ch);
		        }

		        // Build result string
		        StringBuilder result = new StringBuilder();
		        for (char ch : set) {
		            result.append(ch);
		        }

		        System.out.println("String after removing duplicates: " + result);

		        sc.close();
		    }
		}
