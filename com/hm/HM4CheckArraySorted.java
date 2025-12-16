package com.hm;
import java.util.Scanner;
public class HM4CheckArraySorted {

	public static void main(String[] args) {
		

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of elements: ");
		        int n = sc.nextInt();

		        if (n <= 1) {
		            System.out.println("Array is sorted (single element).");
		            return;
		        }

		        int[] arr = new int[n];

		        System.out.println("Enter array elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        boolean ascending = true;
		        boolean descending = true;

		        for (int i = 0; i < n - 1; i++) {
		            if (arr[i] > arr[i + 1]) {
		                ascending = false;
		            }
		            if (arr[i] < arr[i + 1]) {
		                descending = false;
		            }
		        }

		        if (ascending) {
		            System.out.println("Array is sorted in Ascending order.");
		        } else if (descending) {
		            System.out.println("Array is sorted in Descending order.");
		        } else {
		            System.out.println("Array is NOT sorted.");
		        }

		        sc.close();
		    }
		}
