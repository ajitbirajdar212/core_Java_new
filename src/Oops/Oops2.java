package Oops;
abstract class Animal{
    abstract void walk();
    Animal(){
        System.out.println("You are creating a Animal");
    }
    public void eat(){
        System.out.println("Animal eats");
    }


}
class Horse extends Animal{
    Horse(){
        System.out.println("Created horse");
    }

    public void walk(){
        System.out.println("Walks on 4 legs");
    }
}
class chicken extends Animal{

    public void walk(){
        System.out.println("walks on 2 legs");
    }
}

public class Oops2 {
    public static void main(String[] args) {
        Horse horse = new Horse();



    }
}
