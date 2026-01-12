package Multithreading;

public class Test1 extends Thread {
    public void run(){
        System.out.println("Task1");
    }

    public static void main(String[] args) {
        Test1 t = new Test1();
        t.start();
        Test1 t2 = new Test1();
        t2. start();

    }

}
