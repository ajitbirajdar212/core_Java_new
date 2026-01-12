package Collection;

import java.util.Vector;

public class CollectionsDemo2 {
    public static void main(String[] args) {
        Vector v = new Vector();

        v.add("Ajit");
        v.add("Deepak");
        v.add("Sumit");
        v.setElementAt("aaa",2);
        System.out.println(v);
    }

}
