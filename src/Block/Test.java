package Block;

public class Test {
    {
        System.out.println("Normal Block");

    }
    static {
        System.out.println("Static ");
    }
    public  Test(){
        System.out.println("Default Constructor");
    }

    public static void main(String[] args) {
        Test t1 = new Test();
    }
}
