/*
Q14: Create a class for a student having (sno, sname, sprogram)
[example sno-1, sname-sanjay, sprogram-MCA]. Provide functions for reading
and displaying the same information. Also provide a function for comparing
two student objects for equality.
 */

import java.util.Scanner;
class Student {
    private int sno;
    private String sname;
    private String sprogram;
    
    // Default constructor
    public Student() {
        this.sno = 0;
        this.sname = "";
        this.sprogram = "";
    }
    
    // Parameterized constructor
    public Student(int sno, String sname, String sprogram) {
        this.sno = sno;
        this.sname = sname;
        this.sprogram = sprogram;
    }
    
    // Method to read student information
    public void read(Scanner sc) {
        System.out.print("Enter student number: ");
        this.sno = sc.nextInt();
        sc.nextLine(); // Consume newline
        System.out.print("Enter student name: ");
        this.sname = sc.nextLine();
        System.out.print("Enter student program: ");
        this.sprogram = sc.nextLine();
    }
    
    // Method to display student information
    public void display() {
        System.out.println("Student Number: " + sno);
        System.out.println("Student Name: " + sname);
        System.out.println("Student Program: " + sprogram);
    }
    
    // Method to compare two student objects for equality
    public boolean equals(Student other) {
        return (this.sno == other.sno && 
                this.sname.equals(other.sname) && 
                this.sprogram.equals(other.sprogram));
    }
    
    // Method to compare only student numbers
    public boolean hasSameNumber(Student other) {
        return this.sno == other.sno;
    }
    
    // Method to compare only programs
    public boolean hasSameProgram(Student other) {
        return this.sprogram.equals(other.sprogram);
    }
    
    // Getter methods
    public int getSno() {
        return sno;
    }
    
    public String getSname() {
        return sname;
    }
    
    public String getSprogram() {
        return sprogram;
    }
    
    // Setter methods
    public void setSno(int sno) {
        this.sno = sno;
    }
    
    public void setSname(String sname) {
        this.sname = sname;
    }
    
    public void setSprogram(String sprogram) {
        this.sprogram = sprogram;
    }
    
    // Override toString for easy printing
    @Override
    public String toString() {
        return "Student[sno=" + sno + ", sname=" + sname + ", sprogram=" + sprogram + "]";
    }
}

public class _14stud {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Student Information System ===\n");
        // Create first student
        Student student1 = new Student();
        System.out.println("Enter details for Student 1:");
        student1.read(sc);
        // Create second student
        Student student2 = new Student();
        System.out.println("\nEnter details for Student 2:");
        student2.read(sc);
        // Display student information
        System.out.println("\n--- Student Information ---");
        System.out.println("\nStudent 1:");
        student1.display();
        System.out.println("\nStudent 2:");
        student2.display();
        // Compare students
        System.out.println("\n--- Comparison Results ---");
        boolean areEqual = student1.equals(student2);
        System.out.println("Are both students equal? " + areEqual);
        boolean sameSno = student1.hasSameNumber(student2);
        System.out.println("Do they have same student number? " + sameSno);
        boolean sameProgram = student1.hasSameProgram(student2);
        System.out.println("Are they in same program? " + sameProgram);
        sc.close();
    }
}