package Interface;

public interface A {
     static final int a=100;
    public abstract void add();
    public abstract void sub();

    default void start(){
        System.out.println("default method");
    }
    static void test(){
        System.out.println("static method");

    }


}
