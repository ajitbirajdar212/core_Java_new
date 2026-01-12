package abstraction;
abstract class Vehicle{
    abstract void start();

}
class Car1 extends Vehicle{
    void start(){
        System.out.println("car starts with key");

    }
}
public class Scooty extends Vehicle {
    void start(){
        System.out.println("Scooty starts with kick");
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        Scooty s= new Scooty();
        s.start();


    }
}
