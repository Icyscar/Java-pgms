import java.util.*;
class A {
    int a;
    static Scanner s = new Scanner(System.in);  // ONE scanner
    public void read() {
        System.out.print("Enter int value for a: ");
        a = s.nextInt();
    }
    public void disp() {
        System.out.println("a : " + a);
    }
}

class B extends A {
    String b;
    public void read() {
        super.read();
        s.nextLine(); // consume leftover newline
        System.out.print("Enter string value for b: ");
        b = s.nextLine();
    }
    public void disp() {
        super.disp();
        System.out.println("b : " + b);
    }
}

class C extends B {
    float c;
    public void read() {
        super.read();
        System.out.print("Enter float value for c: ");
        c = s.nextFloat();
    }
    public void disp() {
        super.disp();
        System.out.println("c : " + c);
    }
}

public class _16movr {
    public static void main(String[] args) {
        C obj = new C();
        obj.read();
        obj.disp();
    }
}
