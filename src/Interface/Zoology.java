package Interface;
interface Animal{
    void sound();
     default void sleep(){
         System.out.println("Animal sleep");

    }
}
class Dog implements Animal{
    public void sound(){
        System.out.println("Dog barks");
    }
}
public class Zoology {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        a.sleep();
    }
}
