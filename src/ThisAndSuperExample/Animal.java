package ThisAndSuperExample;
class Dog extends Animal{
    String dogName="ABC";
    public void DogClassMethod(){
        System.out.println("Child class method");
    }

}


public class Animal {
    public static void main(String[] args) {
        Dog d1= new Dog();
        d1.DogClassMethod();
        d1.AnimalClassMethod();
    }
    String name = "java";

    public void AnimalClassMethod() {
        System.out.println("Parent Class Method");
    }
}