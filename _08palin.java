/* 
Q8: A function takes an integer argument and returns the reverse of the same. Another
function takes an integer argument and returns true or false if the number is a
palindrome, using the above function.
 */

import java.util.Scanner;
public class _08palin {  
    // Function to reverse a number
    public static int reverseNumber(int num) {
        int reversed = 0;
        int original = Math.abs(num); // Handle negative numbers   
        while (original != 0) {
            int digit = original % 10;
            reversed = reversed * 10 + digit;
            original = original / 10;
        } 
        // Preserve the sign
        if (num < 0) {
            reversed = -reversed;
        }     
        return reversed;
    }
    
    // Function to check if a number is palindrome using reverseNumber()
    public static boolean isPalindrome(int num) {
        // Get the reversed number
        int reversed = reverseNumber(num);    
        // Compare original with reversed
        return (num == reversed);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Number Reversal and Palindrome Checker ===\n");
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        // Demonstrate reverse function
        int reversed = reverseNumber(number);
        System.out.println("\nOriginal number: " + number);
        System.out.println("Reversed number: " + reversed);
        // Check if palindrome
        boolean palindrome = isPalindrome(number);
        System.out.println("\nIs " + number + " a palindrome? " + palindrome);
        sc.close();
    }
}