package abstraction;

abstract class A {
    A(){
        System.out.println("Constructor A");
    }
    void show(){
        System.out.println("method");
    }
    static void fun(){
        System.out.println("static");

    }
    abstract void run();
    public static void main(String[] args) {
        A.fun();


        System.out.println("Helloworld");
    }
}
abstract class test extends A{
    {

    }


}
