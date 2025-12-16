package com.hm;
import java.util.Scanner;
public class HM5matrixmultiplication {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        // Input dimensions
		        System.out.print("Enter rows of Matrix A: ");
		        int r1 = sc.nextInt();
		        System.out.print("Enter columns of Matrix A: ");
		        int c1 = sc.nextInt();

		        System.out.print("Enter rows of Matrix B: ");
		        int r2 = sc.nextInt();
		        System.out.print("Enter columns of Matrix B: ");
		        int c2 = sc.nextInt();

		        // Check compatibility
		        if (c1 != r2) {
		            System.out.println("Matrix multiplication not possible!");
		            return;
		        }

		        int[][] A = new int[r1][c1];
		        int[][] B = new int[r2][c2];
		        int[][] C = new int[r1][c2];

		        // Input Matrix A
		        System.out.println("Enter elements of Matrix A:");
		        for (int i = 0; i < r1; i++) {
		            for (int j = 0; j < c1; j++) {
		                A[i][j] = sc.nextInt();
		            }
		        }

		        // Input Matrix B
		        System.out.println("Enter elements of Matrix B:");
		        for (int i = 0; i < r2; i++) {
		            for (int j = 0; j < c2; j++) {
		                B[i][j] = sc.nextInt();
		            }
		        }

		        // Matrix Multiplication
		        for (int i = 0; i < r1; i++) {
		            for (int j = 0; j < c2; j++) {
		                C[i][j] = 0;
		                for (int k = 0; k < c1; k++) {
		                    C[i][j] += A[i][k] * B[k][j];
		                }
		            }
		        }

		        // Output Result Matrix
		        System.out.println("\nResultant Matrix C (A × B):");
		        for (int i = 0; i < r1; i++) {
		            for (int j = 0; j < c2; j++) {
		                System.out.print(C[i][j] + "\t");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}
