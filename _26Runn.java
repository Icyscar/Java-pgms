import java.io.*;
class MyTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread running: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}

public class _26Runn {
    public static void main(String[] args) {
        MyTask task = new MyTask();     // Runnable object
        Thread t1 = new Thread(task);  // Thread object
        t1.start();                    // start thread
    }
}
