package Collection;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList A = new ArrayList();
        A.add(100);
        A.add(200);
        A.add(300);
        A.add(55);
        A.add(855 );
        System.out.println(A.get(2));
        A.remove(1);
        System.out.println(A.get(2));


    }
}
