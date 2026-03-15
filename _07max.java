/* 
Q7: A function takes two integer arguments and returns the maximum. Use this function
to find the maximum of three numbers
 */

import java.util.Scanner;

public class _07max {
    
    // Function to find maximum of two numbers
    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    
    // Function to find maximum of three numbers using max(int, int)
    public static int maxOfThree(int a, int b, int c) {
        // First find max of a and b, then compare with c
        int maxAB = max(a, b);
        int maxABC = max(maxAB, c);
        return maxABC;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Find Maximum of Three Numbers ===\n");
        
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        
        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();
        
        // Demonstrate max of two numbers
        System.out.println("\n--- Using max(int, int) function ---");
        System.out.println("Maximum of " + num1 + " and " + num2 + " = " + max(num1, num2));
        System.out.println("Maximum of " + num2 + " and " + num3 + " = " + max(num2, num3));
        System.out.println("Maximum of " + num1 + " and " + num3 + " = " + max(num1, num3));
        
        // Find maximum of three numbers
        int maximum = maxOfThree(num1, num2, num3);
        
        System.out.println("\n--- Maximum of Three Numbers ---");
        System.out.println("Maximum of " + num1 + ", " + num2 + ", and " + num3 + " = " + maximum);
        
        sc.close();
    }
}