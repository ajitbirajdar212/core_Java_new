package FunctionalInterfaceExample;

public class Main {
    public static void main(String[] args) {


        printable p = (name) -> System.out.println(name);
        p.print("Test");
        p.show();
        printable.display();
    }
}




