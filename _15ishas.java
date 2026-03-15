import java.io.*;
import java.util.*;
class Person {
    void show() {
        System.out.println("I am a person ");
    }
}

class Student extends Person {
    void study() {
        System.out.println("who is a student");
    }
}

class Talents{
    Person p=new Person();
    void tal(){
        p.show();
        System.out.println("who has lot of Talents");
    }
}

public class _15ishas {
    public static void main(String[] args) {
        Talents t = new Talents();      //HAS-A Rel
        Student s = new Student();      //IS-A Rel
        s.show();   // inherited method
        s.study();
        System.out.println();
        t.tal();
    }
}