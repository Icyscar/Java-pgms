import java.util.*;

class emp {
    int eno;
    String ename;
    float esal;
    Scanner s = new Scanner(System.in);
    void read() {
        System.out.print("Enter emp no: ");
        eno = s.nextInt();
        s.nextLine();
        System.out.print("Enter emp name: ");
        ename = s.nextLine();
        System.out.print("Enter emp salary: ");
        esal = s.nextFloat();
    }
    void disp() {
        System.out.println("Emp no    : " + eno);
        System.out.println("Emp name  : " + ename);
        System.out.println("Emp salary: " + esal);
    }
    boolean compareByEno(int x) {
        return eno == x;
    }
}

public class _18empdet {
    public static void main(String args[]) {
        int n, t;
        boolean found = false;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of employees: ");
        n = s.nextInt();
        System.out.println();
        emp[] e = new emp[n];
        for (int i = 0; i < n; i++) {
            e[i] = new emp();
            e[i].read();
            System.out.println();  
        }
        System.out.println("\nEmployee Details:");
        for (int i = 0; i < n; i++) {
            e[i].disp();
            System.out.println();
        }
        System.out.print("Enter employee number to search: ");
        t = s.nextInt();
        for (int i = 0; i < n; i++) {
            if (e[i].compareByEno(t)) {
                System.out.println("Employee found at position " + (i + 1));
                e[i].disp();
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("Employee not found");
    }
}
