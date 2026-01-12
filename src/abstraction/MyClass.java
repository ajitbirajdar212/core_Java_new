package abstraction;
abstract class MyTest{
    abstract void calculate(int a, int b);

}
class Addition extends MyTest {
    void calculate(int a, int b) {
        int x = a + b;
        System.out.println("Sum:" + x);
    }
}



class Substraction extends MyTest{
    void calculate(int a, int b){
        int y = a-b;
        System.out.println("Subtract:" +y);
    }
}
class Multiplication extends MyTest{
    void calculate(int a, int b){
       int z = a*b;
        System.out.println("Multiplication:" +z);
    }
}
public class MyClass {
    public static void main(String[] args) {
        Addition obj = new Addition();
        Substraction obj1 = new Substraction();
        Multiplication obj2= new Multiplication();
        obj.calculate(20,30);
        obj1.calculate(50,20);
        obj2.calculate(10,20);
    }



}
