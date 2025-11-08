/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    private static final double INCH_TO_METER = 0.0254;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" INCH TO METER CONVERTER ");
        System.out.println("The program converts a value from inches to meters");
        System.out.println("One inch is equal to " + INCH_TO_METER + " meters");
        double inches = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Enter the value in inches: ");
                inches = scanner.nextDouble();
                if (inches < 0) {
                    System.out.println("Error: Please enter a positive number!");
                    System.out.println("Please try again.\n");
                    continue;
                }
                validInput = true; 
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a numeric value!");
                System.out.println("Please try again.\n");
                scanner.next(); // Clear incorrect input
            }
        }
        double meters = inches * INCH_TO_METER;
        System.out.println("CONVERSION RESULT:");
        System.out.printf("%.1f inches is %.1f meters%n", inches, meters);
        scanner.close();
        System.out.println("russkie bukvi ne widet!");
        
    }
}