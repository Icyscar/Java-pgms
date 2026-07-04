import java.util.*;
class Square implements Runnable {
    int n;
    Square(int n) {
        this.n = n;
    }
    public void run() {
        System.out.println("Square of " + n + " = " + (n * n));
    }
}

class Cube implements Runnable {
    int n;
    Cube(int n) {
        this.n = n;
    }
    public void run() {
        System.out.println("Cube of " + n + " = " + (n * n * n));
    }
}

class _29sqcube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        Thread t1 = new Thread(new Square(n));
        Thread t2 = new Thread(new Cube(n));
        t1.start();
        t2.start();
    }
}
