package Interface;

public interface Test3 {
    void login();
    default void m3(){
        System.out.println("Test3 default method");
    }
}
