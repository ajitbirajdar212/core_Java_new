package Interface;
abstract class Test1{
    void m1(){
        System.out.println("m1() method in class test1");
    }
    abstract void m2();
}
interface I1{
    int no = 10;
    void pay();

    void m2();
        }
        class upiPayment implements I1{
            @Override
            public void pay() {
                System.out.println("pay using UPI");
            }

            @Override
            public void m2() {

            }
        }
public class Main {
}
