package StringExample;

public class StringBufferDemo {

    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Ajit");
        s.append(" " + "Dada");
        System.out.println(s);
        s.insert(6,"Spring");
        System.out.println(s);
        s.reverse();
        System.out.println(s);
        s.delete(1,2);
        System.out.println(s );
        s.append("hgj");
        System.out.println(s);
    }
}
