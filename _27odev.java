import java.util.Scanner;
// Thread to print even numbers
class EvenThread implements Runnable {
    int n;
    EvenThread(int n) {
        this.n = n;
    }
    public void run() {
        System.out.println("Even Numbers:");
        for (int i = 2; i <= n; i += 2) {
            System.out.println(i);
        }
    }
}

// Thread to print odd numbers
class OddThread implements Runnable {
    int n;
    OddThread(int n) {
        this.n = n;
    }
    public void run() {
        System.out.println("Odd Numbers:");
        for (int i = 1; i <= n; i += 2) {
            System.out.println(i);
        }
    }
}

public class _27odev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N: ");
        int n = sc.nextInt();
        Thread even = new Thread(new EvenThread(n));
        Thread odd = new Thread(new OddThread(n));
        even.start();
        odd.start();
    }
}
