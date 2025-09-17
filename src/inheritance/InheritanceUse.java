package inheritance;

class parent{
    void test(){
        System.out.println("Test Method");
    }

}

public class InheritanceUse extends parent {
    public static void main(String[] args) {
        parent oo = new parent();
        oo.test();
        InheritanceUse child = new InheritanceUse();
        child.test();
    }
}
