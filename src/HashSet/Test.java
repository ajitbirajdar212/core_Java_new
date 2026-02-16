package HashSet;

import java.util.HashSet;

public class Test {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(25);
        hs.add("Ajit");
        hs.add(100.55);
        hs.add("Xyz");
        hs.add("Ajit");

        System.out.println(hs);
    }
}
