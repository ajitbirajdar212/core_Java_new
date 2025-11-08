package StringExample;

public class Test1 {
    public void operation()
    {
        String s = "Ajit";
        String s1 = "Deepak";
        String s3 = s.concat(s1);
        System.out.println(s3);
    }

    public static void main(String[] args) {
        Test1 t = new Test1();
        t.operation();
    }
 }
