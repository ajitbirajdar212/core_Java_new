package OverridingExample;
class Abc{
    void show(){
        System.out.println("1");
    }

}
public class Test extends Abc{
    void show(){
        System.out.println("2");
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.show();
        Abc t1 = new Abc();
    }
}
