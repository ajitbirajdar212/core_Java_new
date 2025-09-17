package Interface;

public interface Test2 {
    void login();
    default void m2(){
        System.out.println("Test2 default method");
    }

    public static void main(String[] args) {
        Test t1 = new App();
        t1.login();
        Test2 t2 = new App();
        t2.login();
        Test3 t3 = new App();
        t3.login();
    }
}
