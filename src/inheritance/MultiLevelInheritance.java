package inheritance;
class Vehicle{
    void start(){
        System.out.println("Vehicle is start");
    }

}
class Car extends Vehicle{
    void drive()


    {
        System.out.println("car is drivng");
    }
}
class SportsCar extends Car{
    void run(){
        System.out.println("Sport car is running");
    }
}


public class MultiLevelInheritance {
    public static void main(String[] args) {
        SportsCar sc = new SportsCar();
        sc.start();
        sc.drive();
        sc.run();
    }
}
