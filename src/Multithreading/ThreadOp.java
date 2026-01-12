package Multithreading;

public class ThreadOp {
    public static void main(String[] args) {
        System.out.println("Program started");
        int x=10+20;
        System.out.println("sum is "+x);
        Thread t = Thread.currentThread();
        String tname= t.getName();
        System.out.println("Current running thread is "+tname  );

        System.out.println("Program ended");

    }
}
