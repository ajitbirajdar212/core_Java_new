package FunctionalInterfaceExample;

public interface printable {
    void print(String name);

    default void show(){
        System.out.println("default");

    }
    static void display() {
        System.out.println("Static");
    }


}
