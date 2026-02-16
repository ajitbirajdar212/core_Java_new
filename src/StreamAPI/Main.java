package StreamAPI;


import java.util.concurrent.Callable;

public class Main {
    public static void main(String[] args) {
        System.out.println("My System start...");


        MyInter i = new MyInter() {
            @Override
            public void sayHello() {
                System.out.println("This is first anonymous class");
            }
        };
            i.sayHello();
            MyInter i2 = new MyInter() {
                @Override
                public void sayHello() {
                    System.out.println("This is anonymous class");
                }
            };
            i2.sayHello();
    }
}
