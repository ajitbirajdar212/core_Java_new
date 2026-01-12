package Multithreading;

public class DeadlockExample {
    private static final Object resourse1 = new Object();
    private static final Object resourse2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            synchronized (resourse1){
                System.out.println("Thread 1 : Holding resourse 1...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("thread 1 : waiting for resourse 2...");
                synchronized (resourse2){
                    System.out.println("Thread 1 : Holding resourse 1 and 2...");
                }
            }

        });
        Thread t2 = new Thread(()->{
            synchronized (resourse2) {
                System.out.println("Thread 2 : Holding resourse 1...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                 System.out.println("thread 2 : waiting for resourse 1...");
                synchronized (resourse2) {
                    System.out.println("Thread 2 : Holding resourse 1 and 2...");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
