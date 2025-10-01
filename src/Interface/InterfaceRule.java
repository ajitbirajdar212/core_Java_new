package Interface;
interface ABCD{
    void test();
}
interface XYZ{
    int add(int a, int b);
}
abstract class InterfaceAbstract implements ABCD,XYZ{

}
class Normal extends InterfaceAbstract{
    @Override
    public void test() {
        System.out.println("ABCD override method00");
    }
    @Override
    public int add(int a, int b) {
        System.out.println("XYZ override method");
        return a+b;
    }
}

public class InterfaceRule {
    public static void main(String[] args) {
    Normal ob= new Normal();
    ob.add(10,20);
    ob.test();
    }

}
