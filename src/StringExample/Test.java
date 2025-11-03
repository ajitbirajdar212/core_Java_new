package StringExample;

public class Test {
    public void operation(){
        String s="Java";
        String s1="Java";
        String s2 = new String("Java");
        System.out.println(s.equals(s2));
        System.out.println(s.equals(s1));
        System.out.println(s==s2);
        System.out.println(s==s1);

    }

    public static void main(String[] args) {
        Test t1 = new Test();
        t1.operation();

    }
}
