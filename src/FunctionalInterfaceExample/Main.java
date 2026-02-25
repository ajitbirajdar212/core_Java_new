package FunctionalInterfaceExample;

public class Main {
    public static void main(String[] args) {

        Demo d= (a,b)-> System.out.println(a+b);
        d.add(10,20);
    }
}




