package com.hm;
import java.util.*;
public class HM10Removeduplicates {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of elements in the list: ");
		        int n = sc.nextInt();

		        List<Integer> list = new ArrayList<>();

		        System.out.println("Enter the elements:");
		        for (int i = 0; i < n; i++) {
		            list.add(sc.nextInt());
		        }

		        System.out.println("\nOriginal List: " + list);

		        // Remove duplicates using LinkedHashSet to preserve order
		        Set<Integer> set = new LinkedHashSet<>(list);

		        // Convert back to list
		        List<Integer> uniqueList = new ArrayList<>(set);

		        System.out.println("List after removing duplicates: " + uniqueList);

		        sc.close();
		    }
		}