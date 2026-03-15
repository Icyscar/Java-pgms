/* 
Q10: Display from n - 1 and 1-n using recursive functions.
 */
import java.util.Scanner;
public class _10recfn {
    // Recursive function to print from n to 1 (descending)
    public static void printDescending(int n) {
        if (n < 1) {
            return; // Base case
        }
        System.out.print(n + " ");
        printDescending(n - 1); // Recursive call
    }
    
    // Recursive function to print from 1 to n (ascending)
    public static void printAscending(int n) {
        if (n < 1) {
            return; // Base case
        }
        printAscending(n - 1); // Recursive call first
        System.out.print(n + " ");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);       
        System.out.println("=== Recursive Number Display ===\n");     
        System.out.print("Enter a positive integer (n): ");
        int n = sc.nextInt(); 
        if (n < 1) {
            System.out.println("Please enter a positive integer!");
            sc.close();
            return;
        } 
        System.out.println("\n--- Display from n to 1 (Descending) ---");
        System.out.print("Output: ");
        printDescending(n);
        System.out.println();      
        System.out.println("\n--- Display from 1 to n (Ascending) ---");
        System.out.print("Output: ");
        printAscending(n);
        System.out.println(); 
        sc.close();
    }
}