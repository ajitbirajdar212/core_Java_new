package Interface;

public class child implements A {
    public static void main(String[] args) {
    child c1 = new child();
    c1.add();
    c1.sub();
    c1.start();
    A.test();
    }
    @Override
    public void add(){
        System.out.println("add method");
    }
    @Override public void sub(){
        System.out.println("sub method");
    }
}
