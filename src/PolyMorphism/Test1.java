package PolyMorphism;

public class Test1 {
    void show(){
        System.out.println("1");
    }

}
class Abc extends Test1 {
    void show(){
        System.out.println("2");
    }

    public static void main(String[] args) {
        Test1 t = new Test1();
        t.show();
        Abc a= new Abc();
        a.show();

    }
}
