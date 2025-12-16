package com.hm;
import java.util.Scanner;



	
		
		// Interface
		interface Calculator {
		    double add(double a, double b);
		    double subtract(double a, double b);
		    double multiply(double a, double b);
		    double divide(double a, double b);
		}

		// Scientific Calculator implementation
		class ScientificCalculator implements Calculator {

		    @Override
		    public double add(double a, double b) {
		        return a + b;
		    }

		    @Override
		    public double subtract(double a, double b) {
		        return a - b;
		    }

		    @Override
		    public double multiply(double a, double b) {
		        return a * b;
		    }

		    @Override
		    public double divide(double a, double b) {
		        if (b == 0) throw new ArithmeticException("Division by zero!");
		        return a / b;
		    }

		    // Additional scientific functions
		    public double power(double a, double b) {
		        return Math.pow(a, b);
		    }

		    public double squareRoot(double a) {
		        return Math.sqrt(a);
		    }

		    public double sin(double a) {
		        return Math.sin(Math.toRadians(a));
		    }

		    public double cos(double a) {
		        return Math.cos(Math.toRadians(a));
		    }
		}

		// Financial Calculator implementation
		class FinancialCalculator implements Calculator {

		    @Override
		    public double add(double a, double b) {
		        return a + b;
		    }

		    @Override
		    public double subtract(double a, double b) {
		        return a - b;
		    }

		    @Override
		    public double multiply(double a, double b) {
		        return a * b;
		    }

		    @Override
		    public double divide(double a, double b) {
		        if (b == 0) throw new ArithmeticException("Division by zero!");
		        return a / b;
		    }

		    // Additional financial functions
		    public double simpleInterest(double principal, double rate, double time) {
		        return (principal * rate * time) / 100;
		    }

		    public double compoundInterest(double principal, double rate, double time) {
		        return principal * Math.pow((1 + rate / 100), time) - principal;
		    }
		}

		// Demo class
		public class HM8Calculatorinterface {
		

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Scientific Calculator usage
		        ScientificCalculator sciCalc = new ScientificCalculator();
		        System.out.println("Scientific Calculator:");
		        System.out.println("2 + 3 = " + sciCalc.add(2, 3));
		        System.out.println("5 ^ 3 = " + sciCalc.power(5, 3));
		        System.out.println("Square root of 16 = " + sciCalc.squareRoot(16));
		        System.out.println("Sin 30° = " + sciCalc.sin(30));
		        System.out.println("Cos 60° = " + sciCalc.cos(60));

		        System.out.println("\nFinancial Calculator:");
		        FinancialCalculator finCalc = new FinancialCalculator();
		        System.out.println("1000 + 500 = " + finCalc.add(1000, 500));
		        System.out.println("Simple Interest (P=1000, R=5%, T=2) = " + finCalc.simpleInterest(1000, 5, 2));
		        System.out.println("Compound Interest (P=1000, R=5%, T=2) = " + finCalc.compoundInterest(1000, 5, 2));

		        sc.close();
		    }
		}
