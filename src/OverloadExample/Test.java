package OverloadExample;

public class Test {

    void show(Object a){
        System.out.println("Object method");
    }
    void show(String b){
        System.out.println("String method");
    }

    public static void main(String[] args) {
        Test obj = new Test();
        obj.show("object");
    }
}
