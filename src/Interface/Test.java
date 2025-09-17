package Interface;

public interface Test {
    void login();
    default void m1(){
        System.out.println("Test default method");
    }
}
