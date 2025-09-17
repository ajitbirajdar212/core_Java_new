package abstraction;

public class B extends A{
    public static void main(String[] args) {
        B b1 = new B();
        b1.add();
        b1.sub();

    }
        @Override
                public void sub(){
            System.out.println("implemented abstract method");


    }
}
