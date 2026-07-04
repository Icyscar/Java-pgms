import java.io.*;
class Printer {
    void printDocument(String docName) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(docName + " printing page " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Error");
            }
        }
        System.out.println(docName + " printing completed\n");
    }
}

class PrintJob implements Runnable {
    Printer printer;
    String document;
    PrintJob(Printer printer, String document) {
        this.printer = printer;
        this.document = document;
    }
    public void run() {
        printer.printDocument(document);
    }
}

// Main class
public class _30prque {
    public static void main(String[] args) {
        Printer printer = new Printer();   // shared printer
        Thread t1 = new Thread(new PrintJob(printer, "Document_A"));
        Thread t2 = new Thread(new PrintJob(printer, "Document_B"));
        Thread t3 = new Thread(new PrintJob(printer, "Document_C"));
        t1.start();
        t2.start();
        t3.start();
    }
}
