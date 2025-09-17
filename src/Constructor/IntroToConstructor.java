package Constructor;

public class IntroToConstructor {

    IntroToConstructor(){
        System.out.println("This is constructor");
        return;
    }
    void IntroToConstructor(){
        System.out.println("This is Method same name as class name");

    }
    void test(){
        System.out.println("This is method");


    }

    public static void main(String[] args) {
        IntroToConstructor obj = new IntroToConstructor();
    }
}
