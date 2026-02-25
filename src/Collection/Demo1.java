package Collection;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        System.out.println(list.get(1));
        list.set(1,200);


      //  list.add(2,1000);
       // list.clear();
       // list.remove(Integer.valueOf(0));
      //  System.out.println(list.indexOf(10));
        System.out.println(list.lastIndexOf(2));

        System.out.println(list);


    }
}
