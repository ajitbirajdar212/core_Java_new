package Constructor;
class Animal{
    String color = "White";
    void eat(){
        System.out.println("Animal eats food");
    }
    Animal(){
        System.out.println("Animal Constructor called");
    }
}
class Dog extends Animal{
    String color = "Black";
    Dog(){
        super();
        System.out.println("Dog Constructor called");
    }

void printColor(){
    System.out.println("Dog color: " + color);
    System.out.println("Animal color " + super.color);
}
void eat(){
        super.eat();
    System.out.println("Dog eats meat");

   }
}


public class TestSuper {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.printColor();
        d.eat();
    }
}
