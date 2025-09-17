package OverloadExample;

public class Operation {
    public void add(int a ,int b){
        int c = a+b;
        System.out.println("addition of two no="+c);
    }
    public void add(int a,int b, int d){
        int c= a+b+d;
        System.out.println("addition of three no="+c);
    }
    public static void main(String[] args) {
        Operation obj= new Operation();
        obj.add(10,20);
        obj.add(10,20,30);

    }
}
