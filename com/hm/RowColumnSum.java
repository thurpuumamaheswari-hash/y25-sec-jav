package com.hm;
import java.util.Scanner;
public class RowColumnSum {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();

		        System.out.print("Enter number of columns: ");
		        int cols = sc.nextInt();

		        int[][] matrix = new int[rows][cols];

		        System.out.println("Enter matrix elements:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                matrix[i][j] = sc.nextInt();
		            }
		        }

		        // Row-wise sum
		        System.out.println("\nRow-wise Sum:");
		        for (int i = 0; i < rows; i++) {
		            int rowSum = 0;
		            for (int j = 0; j < cols; j++) {
		                rowSum += matrix[i][j];
		            }
		            System.out.println("Sum of Row " + (i + 1) + " = " + rowSum);
		        }

		        // Column-wise sum
		        System.out.println("\nColumn-wise Sum:");
		        for (int j = 0; j < cols; j++) {
		            int colSum = 0;
		            for (int i = 0; i < rows; i++) {
		                colSum += matrix[i][j];
		            }
		            System.out.println("Sum of Column " + (j + 1) + " = " + colSum);
		        }

		        sc.close();
		    }
		}
