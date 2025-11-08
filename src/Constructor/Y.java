package Constructor;
class X{
    int a;
    int b;
    public void show(int a,int b){
        this.a = a;
        this.b =b;

    }
}

public class Y {
    public static void main(String[] args) {
        X obj = new X();
        obj.show(2,3);
        System.out.println(obj.a);
        System.out.println(obj.b);
    }
}
