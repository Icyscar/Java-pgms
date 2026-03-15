/*
Q12: Create a class complex having real and imaginary as data members
and provide function for read, display, add and multiply
 */

import java.util.Scanner;
class Complex {
    private double real;
    private double imaginary;
    
    // Default constructor
    public Complex() {
        this.real = 0;
        this.imaginary = 0;
    }
    
    // Parameterized constructor
    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }
    
    // Method to read complex number
    public void read(Scanner sc) {
        System.out.print("Enter real part: ");
        this.real = sc.nextDouble();
        System.out.print("Enter imaginary part: ");
        this.imaginary = sc.nextDouble();
    }
    
    // Method to display complex number
    public void display() {
        if (imaginary >= 0) {
            System.out.println(real + " + " + imaginary + "i");
        } else {
            System.out.println(real + " - " + Math.abs(imaginary) + "i");
        }
    }
    
    // Method to add two complex numbers
    public Complex add(Complex other) {
        Complex result = new Complex();
        result.real = this.real + other.real;
        result.imaginary = this.imaginary + other.imaginary;
        return result;
    }
    
    // Method to multiply two complex numbers
    // (a + bi) * (c + di) = (ac - bd) + (ad + bc)i
    public Complex multiply(Complex other) {
        Complex result = new Complex();
        result.real = (this.real * other.real) - (this.imaginary * other.imaginary);
        result.imaginary = (this.real * other.imaginary) + (this.imaginary * other.real);
        return result;
    }
    
    // Getter methods
    public double getReal() {
        return real;
    }
    
    public double getImaginary() {
        return imaginary;
    }
    
    // Setter methods
    public void setReal(double real) {
        this.real = real;
    }
    
    public void setImaginary(double imaginary) {
        this.imaginary = imaginary;
    }
}

public class _12complex{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Complex Number Operations ===\n"); 
        // Create first complex number
        Complex c1 = new Complex();
        System.out.println("Enter first complex number:");
        c1.read(sc);
        // Create second complex number
        Complex c2 = new Complex();
        System.out.println("\nEnter second complex number:");
        c2.read(sc);
        // Display the complex numbers
        System.out.println("\n--- Input Complex Numbers ---");
        System.out.print("First complex number: ");
        c1.display();
        System.out.print("Second complex number: ");
        c2.display();
        // Addition
        System.out.println("\n--- Addition ---");
        Complex sum = c1.add(c2);
        System.out.print("Sum: ");
        sum.display();
        // Multiplication
        System.out.println("\n--- Multiplication ---");
        Complex product = c1.multiply(c2);
        System.out.print("Product: ");
        product.display();
        sc.close();
    }
}