package StreamAPI;

public class RefDemo {
    public static void main(String[] args) {
        System.out.println("Learning Method reference...");
        //provide the implementation of workInter
        WorkInter workInter = Stuff::doStuff;



        workInter.doTask();

        Runnable runnable = Stuff::threadTask;

        Thread d = new Thread(runnable);
        d.start();
    }
}
