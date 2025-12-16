package com.hm;
import java.util.Scanner;
public class Hm1Temperatureconverter {

		    // Convert Celsius to Fahrenheit
		    public static double celsiusToFahrenheit(double c) {
		        return (c * 9 / 5) + 32;
		    }

		    // Convert Celsius to Kelvin
		    public static double celsiusToKelvin(double c) {
		        return c + 273.15;
		    }

		    // Convert Fahrenheit to Celsius
		    public static double fahrenheitToCelsius(double f) {
		        return (f - 32) * 5 / 9;
		    }

		    // Convert Fahrenheit to Kelvin
		    public static double fahrenheitToKelvin(double f) {
		        return (f - 32) * 5 / 9 + 273.15;
		    }

		    // Convert Kelvin to Celsius
		    public static double kelvinToCelsius(double k) {
		        return k - 273.15;
		    }

		    // Convert Kelvin to Fahrenheit
		    public static double kelvinToFahrenheit(double k) {
		        return (k - 273.15) * 9 / 5 + 32;
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        int choice;
		        double inputTemp, result;

		        do {
		            System.out.println("\n--- Temperature Conversion Utility ---");
		            System.out.println("1. Celsius to Fahrenheit");
		            System.out.println("2. Celsius to Kelvin");
		            System.out.println("3. Fahrenheit to Celsius");
		            System.out.println("4. Fahrenheit to Kelvin");
		            System.out.println("5. Kelvin to Celsius");
		            System.out.println("6. Kelvin to Fahrenheit");
		            System.out.println("0. Exit");
		            System.out.print("Enter your choice: ");
		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    System.out.print("Enter temperature in Celsius: ");
		                    inputTemp = sc.nextDouble();
		                    result = celsiusToFahrenheit(inputTemp);
		                    System.out.println(inputTemp + " °C = " + result + " °F");
		                    break;
		                case 2:
		                    System.out.print("Enter temperature in Celsius: ");
		                    inputTemp = sc.nextDouble();
		                    result = celsiusToKelvin(inputTemp);
		                    System.out.println(inputTemp + " °C = " + result + " K");
		                    break;
		                case 3:
		                    System.out.print("Enter temperature in Fahrenheit: ");
		                    inputTemp = sc.nextDouble();
		                    result = fahrenheitToCelsius(inputTemp);
		                    System.out.println(inputTemp + " °F = " + result + " °C");
		                    break;
		                case 4:
		                    System.out.print("Enter temperature in Fahrenheit: ");
		                    inputTemp = sc.nextDouble();
		                    result = fahrenheitToKelvin(inputTemp);
		                    System.out.println(inputTemp + " °F = " + result + " K");
		                    break;
		                case 5:
		                    System.out.print("Enter temperature in Kelvin: ");
		                    inputTemp = sc.nextDouble();
		                    result = kelvinToCelsius(inputTemp);
		                    System.out.println(inputTemp + " K = " + result + " °C");
		                    break;
		                case 6:
		                    System.out.print("Enter temperature in Kelvin: ");
		                    inputTemp = sc.nextDouble();
		                    result = kelvinToFahrenheit(inputTemp);
		                    System.out.println(inputTemp + " K = " + result + " °F");
		                    break;
		                case 0:
		                    System.out.println("Exiting...");
		                    break;
		                default:
		                    System.out.println("Invalid choice! Try again.");
		            }
		        } while (choice != 0);

		        sc.close();
		    }
		}
