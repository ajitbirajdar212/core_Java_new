package Collection;
import java.util.ArrayList;
import java.util.HashSet;

public class Test2 {
    public static void main(String[] args) {
        ArrayList a1 = new ArrayList<>();
        a1.add("Deepak");
        a1.add("Ashu");
        a1.add("Rahul");
        HashSet hs = new HashSet(a1);
        hs.add(10);
        hs.add("Ajit");
        hs.add(100.55);


        System.out.println(hs.size());

    }


}
