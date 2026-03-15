import java.util.Scanner;
// Interface
interface ishape {
    void draw();
    void mov();
}

class Circle implements ishape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
    public void mov() {
        System.out.println("Moving Circle");
    }
}

class Rectangle implements ishape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
    public void mov() {
        System.out.println("Moving Rectangle");
    }
}

public class _20shape {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ishape ref;   // interface reference
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.print("Enter your choice: ");
        int ch = s.nextInt();
        if (ch == 1) {
            ref = new Circle();
        } else if (ch == 2) {
            ref = new Rectangle();
        } else {
            System.out.println("Invalid choice");
            return;
        }
        ref.draw();  // runtime polymorphism
        ref.mov();
    }
}
