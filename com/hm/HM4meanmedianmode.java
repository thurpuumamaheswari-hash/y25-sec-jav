package com.hm;
import java.util.*;
public class HM4meanmedianmode {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of elements: ");
		        int n = sc.nextInt();

		        if (n <= 0) {
		            System.out.println("Invalid number of elements.");
		            return;
		        }

		        int[] arr = new int[n];
		        System.out.println("Enter the elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        // Mean
		        double sum = 0;
		        for (int num : arr) {
		            sum += num;
		        }
		        double mean = sum / n;

		        // Median
		        Arrays.sort(arr);
		        double median;
		        if (n % 2 == 0) {
		            median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
		        } else {
		            median = arr[n / 2];
		        }

		        // Mode
		        Map<Integer, Integer> frequencyMap = new HashMap<>();
		        for (int num : arr) {
		            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
		        }

		        int mode = arr[0];
		        int maxCount = 0;

		        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
		            if (entry.getValue() > maxCount) {
		                maxCount = entry.getValue();
		                mode = entry.getKey();
		            }
		        }

		        System.out.println("\nResults:");
		        System.out.println("Mean   = " + mean);
		        System.out.println("Median = " + median);
		        System.out.println("Mode   = " + mode);

		        sc.close();
		    }
		}