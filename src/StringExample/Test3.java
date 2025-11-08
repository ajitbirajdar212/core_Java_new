package StringExample;

public class Test3 {
    public void operation(){
        String s = "java";
        String s1 = "  Ajit";
        String s2 = "Program";
        System.out.println(s.length());
        System.out.println(s.charAt(2));
        System.out.println(s.substring(1,3));
        System.out.println(s.contains("av"));
        System.out.println(s.equals("Java"));
        System.out.println(s.equalsIgnoreCase("JAva"));
        System.out.println(s.toUpperCase());
        System.out.println(s1.trim());
        System.out.println(s2.replace('a','p'));
    }
    public static void main(String[] args) {
        Test3 t = new Test3();
        t.operation();
    }
}
