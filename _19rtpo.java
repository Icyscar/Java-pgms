import java.io.*;
import java.util.*;
// Interface
interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class _19rtpo {
    public static void main(String[] args) {

        Shape s;
        s = new Circle();      // Upcasting
        s.draw();              // Calls Circle's draw()
        s = new Rectangle();   // Upcasting
        s.draw();              // Calls Rectangle's draw()
    }
}
