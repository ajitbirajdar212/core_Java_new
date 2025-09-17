package inheritance;
class A {
    int a,b,c;
    void Add(){
        a=10;b=20;
        c= a+b;
        System.out.println("sum of two numbers " +c);

        }
        void sub(){
        a =200;
        b = 100;
        c= a-b;
            System.out.println("sub of two numbers " +c);
        }
    }
class B extends A{
    void mul(){
        a=20;b=10;
        c=a*b;
        System.out.println("mul of two numbers " +c);
    }
    void div(){
        a=30;b=15;
        c= a/b;
        System.out.println("div of two numbers " +c);
    }

}
class C extends B{
    void rem(){
        a=40;b=9;
        c= a % b;
        System.out.println("rem of two numbers " +c);
    }
}

public class Test  {
    public static void main(String[] args) {
        C r = new C();
        r.Add();
        r.sub();
        r.mul();
        r.div();
        r.rem();

    }

}
