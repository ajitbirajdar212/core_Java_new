package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ItrDemo {
    public static void main(String[] args) {
        List l = new ArrayList();
        l.add(10);
        l.add("Ajit");
        l.add("Deepak");
        Iterator itr=l.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

    }
}
