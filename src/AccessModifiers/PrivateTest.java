package AccessModifiers;
class PrivateParent{
    void test(){
        System.out.println("test method");
    }

}

public class PrivateTest extends PrivateParent{
    public static void main(String[] args) {
        PrivateTest obj = new PrivateTest();
        obj.test();

    }

}
