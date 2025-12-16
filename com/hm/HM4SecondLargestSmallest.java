package com.hm;
import java.util.Scanner;
public class HM4SecondLargestSmallest {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of elements: ");
		        int n = sc.nextInt();

		        if (n < 2) {
		            System.out.println("Array must have at least two elements.");
		            return;
		        }

		        int[] arr = new int[n];

		        System.out.println("Enter array elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        int largest = Integer.MIN_VALUE;
		        int secondLargest = Integer.MIN_VALUE;
		        int smallest = Integer.MAX_VALUE;
		        int secondSmallest = Integer.MAX_VALUE;

		        for (int num : arr) {
		            // For largest & second largest
		            if (num > largest) {
		                secondLargest = largest;
		                largest = num;
		            } else if (num > secondLargest && num != largest) {
		                secondLargest = num;
		            }

		            // For smallest & second smallest
		            if (num < smallest) {
		                secondSmallest = smallest;
		                smallest = num;
		            } else if (num < secondSmallest && num != smallest) {
		                secondSmallest = num;
		            }
		        }

		        if (secondLargest == Integer.MIN_VALUE || secondSmallest == Integer.MAX_VALUE) {
		            System.out.println("Second largest or second smallest element does not exist (duplicate values).");
		        } else {
		            System.out.println("Second Largest Element  : " + secondLargest);
		            System.out.println("Second Smallest Element : " + secondSmallest);
		        }

		        sc.close();
		    }
		}
