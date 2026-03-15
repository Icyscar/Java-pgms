import java.util.Scanner;
class A {
    int a;
    A(int x) {
        a = x;
    }
    void display() {
        System.out.println("Value of a (from class A): " + a);
    }
}

class B extends A {
    int b;
    B(int x, int y) {
        super(x);   // calls constructor of class A
        b = y;
    }
    void display() {
        super.display();  // calls overridden method
        System.out.println("Value of b (from class B): " + b);
    }
}

public class _17super {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter value for a: ");
        int a = s.nextInt();
        System.out.print("Enter value for b: ");
        int b = s.nextInt();
        B obj = new B(a, b);
        obj.display();
    }
}
