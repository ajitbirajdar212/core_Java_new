package inheritance;
class Animal2{
    String name = "Java";

    public void Animal2ClassMethod(){
        System.out.println("Parent class Method");
    }
}
class Dog extends Animal2 {
  String dogName="ABC";
  public void test(){
      super.Animal2ClassMethod();
      System.out.println("test method in child");
  }
  public void DogClassMethod(){
      this.test();
      System.out.println("Child class Method"+","+this.dogName);
      System.out.println("Child class Method"+","+super.name);

  }

}
public class ThisAndSuper {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.DogClassMethod();
        d1.Animal2ClassMethod();

    }
}
