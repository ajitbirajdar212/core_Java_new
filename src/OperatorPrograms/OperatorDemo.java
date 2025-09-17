package OperatorPrograms;

public class OperatorDemo {
    public static void main(String[] args) {
        int x = 4;
        int y = ++x;
        System.out.println(x);
        System.out.println(y);

        y = x++;
        System.out.println(y);
        y = --x;
        System.out.println(y);
    }
}
