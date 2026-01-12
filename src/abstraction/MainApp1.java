package abstraction;
class Car{
    int no_of_tyres = 4;
    void displayTyres(){
        System.out.println("No of tyres: "+no_of_tyres);

    }
    void start(){
        System.out.println("Starts with key");
    }
}
class Scooter
{
    int no_of_tyres = 2;
    void displayTyres(){
        System.out.println("No of tyres : "+no_of_tyres);
    }
    void start(){
        System.out.println("Starts with kick");
    }
}
public class MainApp1 {
    public static void main(String[] args) {
        Car car = new Car();
        car.displayTyres();
        car.start();

        Scooty scooter = new Scooty();


    }
}
