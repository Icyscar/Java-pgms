/*
Q13: Create a class for CString having a string data member and provide
functions for read, display, compare (return Boolean value), add and concatenate
*/

import java.util.Scanner;
class CString {
    private String str;
    
    // Default constructor
    public CString() {
        this.str = "";
    }
    
    // Parameterized constructor
    public CString(String str) {
        this.str = str;
    }
    
    // Method to read string
    public void read(Scanner sc) {
        System.out.print("Enter string: ");
        this.str = sc.nextLine();
    }
    
    // Method to display string
    public void display() {
        System.out.println("String: " + str);
    }
    
    // Method to compare two strings (returns boolean)
    public boolean compare(CString other) {
        return this.str.equals(other.str);
    }
    
    // Method to compare ignoring case
    public boolean compareIgnoreCase(CString other) {
        return this.str.equalsIgnoreCase(other.str);
    }
    
    // Method to add/concatenate two strings and return new CString
    public CString add(CString other) {
        return new CString(this.str + other.str);
    }
    
    // Method to concatenate with another CString (modifies current object)
    public void concatenate(CString other) {
        this.str = this.str + other.str;
    }
    
    // Method to concatenate with a regular string
    public void concatenate(String other) {
        this.str = this.str + other;
    }
    
    // Getter method
    public String getString() {
        return str;
    }
    
    // Setter method
    public void setString(String str) {
        this.str = str;
    }
    
    // Method to get length
    public int length() {
        return str.length();
    }
    
    // Method to convert to uppercase
    public CString toUpperCase() {
        return new CString(str.toUpperCase());
    }
    
    // Method to convert to lowercase
    public CString toLowerCase() {
        return new CString(str.toLowerCase());
    }
}

public class _13string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CString Class Operations ===\n");
        // Create first CString
        CString str1 = new CString();
        System.out.println("Enter first string:");
        str1.read(sc);
        // Create second CString
        CString str2 = new CString();
        System.out.println("\nEnter second string:");
        str2.read(sc);
        // Display strings
        System.out.println("\n--- Display Strings ---");
        System.out.print("First ");
        str1.display();
        System.out.print("Second ");
        str2.display();
        // Compare strings
        System.out.println("\n--- Compare Strings ---");
        boolean areEqual = str1.compare(str2);
        System.out.println("Are strings equal? " + areEqual);
        boolean areEqualIgnoreCase = str1.compareIgnoreCase(str2);
        System.out.println("Are strings equal (ignoring case)? " + areEqualIgnoreCase);
        // Add strings (creates new CString)
        System.out.println("\n--- Add Strings (Returns New CString) ---");
        CString str3 = str1.add(str2);
        System.out.print("Result of adding str1 and str2: ");
        str3.display();
        // Concatenate strings (modifies original)
        System.out.println("\n--- Concatenate Strings (Modifies Original) ---");
        CString str4 = new CString(str1.getString()); // Create copy
        System.out.print("Before concatenation: ");
        str4.display();   
        str4.concatenate(str2);
        System.out.print("After concatenation: ");
        str4.display();
        sc.close();
    }
}