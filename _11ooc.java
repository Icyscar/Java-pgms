/* 
Q11: Create a program for adding, subtracting, multiplying and dividing two numbers
using object-oriented concepts */

import java.util.Scanner;

// Calculator class demonstrating OOP concepts
class Calculator {
    // Private data members (Encapsulation)
    private double num1;
    private double num2;
    
    // Constructor
    public Calculator() {
        this.num1 = 0;
        this.num2 = 0;
    }
    
    // Parameterized constructor
    public Calculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    
    // Setter methods
    public void setNum1(double num1) {
        this.num1 = num1;
    }
    
    public void setNum2(double num2) {
        this.num2 = num2;
    }
    
    public void setNumbers(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    
    // Getter methods
    public double getNum1() {
        return num1;
    }
    
    public double getNum2() {
        return num2;
    }
    
    // Method for addition
    public double add() {
        return num1 + num2;
    }
    
    // Method for subtraction
    public double subtract() {
        return num1 - num2;
    }
    
    // Method for multiplication
    public double multiply() {
        return num1 * num2;
    }
    
    // Method for division
    public double divide() {
        if (num2 == 0) {
            System.out.println("Error: Division by zero!");
            return Double.NaN;
        }
        return num1 / num2;
    }
    
}

public class _11ooc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== OOP Calculator ===\n");
        // Create calculator object using default constructor
        Calculator calc = new Calculator();
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();
        // Set numbers using setter methods
        calc.setNumbers(num1, num2);
        // Interactive menu
        System.out.println("\n\n=== Interactive Calculator ===");
        boolean continueCalc = true; 
        while (continueCalc) {
            System.out.println("\nMenu:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Change Numbers");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");   
            int choice = sc.nextInt();     
            switch (choice) {
                case 1:
                    System.out.println("Result: " + calc.add());
                    break;
                case 2:
                    System.out.println("Result: " + calc.subtract());
                    break;
                case 3:
                    System.out.println("Result: " + calc.multiply());
                    break;
                case 4:
                    double result = calc.divide();
                    if (!Double.isNaN(result)) {
                        System.out.println("Result: " + result);
                    }
                    break;
                case 5:
                    System.out.print("Enter first number: ");
                    calc.setNum1(sc.nextDouble());
                    System.out.print("Enter second number: ");
                    calc.setNum2(sc.nextDouble());
                    System.out.println("Numbers updated!");
                    break;
                case 6:
                    continueCalc = false;
                    System.out.println("Thank you for using the calculator!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }       
        sc.close();
    }
}