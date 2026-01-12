package Multithreading;

public class Company {
    int n;
  synchronized public void produce_item(int n){
        this.n=n;
        System.out.println("Produced : "+this.n);
    }
  synchronized public  int consume_item(int i){
        System.out.println("Consumed : "+this.n);
        return this.n;

    }
}
class Producer extends Thread{
    Company c;
    Producer(Company c){
        this.c=c;

    }
    public void run() {
        int i = 1;
        while (true) {
            this.c.produce_item(i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {

            }
            i++;
        }

    }

    }
class Consumer extends Thread{
        Company c;
        Consumer(Company c){
            this.c=c;

        }



    public void run() {
            int i=1;
            while(true){
                this.c.consume_item(i);
                try{
                    Thread.sleep(1000);


            } catch (Exception e) {

                }
            }
    }
}
class Main{
    public static void main(String[] args) {
        Company comp = new Company();

        Producer p = new Producer(comp);
        Consumer c = new Consumer(comp);
        p.start();
        c.start();
    }
}
