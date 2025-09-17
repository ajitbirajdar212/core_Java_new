package arrayandloops;

public class Swapping2Numbers {
    public static void main(String[] args) {
        int a=20;
        int b=30;
        System.out.println("before swapping values are.."+a+"  "+b);

        int t=a;
        a = b;
        b = t;
        System.out.println("after swapping values are.."+a+" "+b);
    }
}
