package P2;

import P1.Vehicle;

public class Car  extends Vehicle {
    @Override
    public void start(){
        System.out.println("vehicle is start with key");
    }
    @Override
    protected void service(){
        System.out.println("vehicle is servicing in garage");
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.start();
        myCar.service();
    }

}
