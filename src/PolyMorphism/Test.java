package PolyMorphism;

public class Test {
    void show(String a){
        System.out.println("Ajit");
    }
    void show(){
        System.out.println("1");

    }

    public static void main(String[] args) {
        Test t = new Test();
        t.show("A");
        t.show();


    }
}
