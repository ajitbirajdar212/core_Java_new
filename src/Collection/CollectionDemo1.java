package Collection;

import java.util.LinkedList;

public class CollectionDemo1 {
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.add("AJIT");
        l1.add("Deepak");
        l1.add(100);
        l1.add(125.7);
        System.out.println(l1);
        l1.removeFirst();
        System.out.println(l1);

    }
}
