package Collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;



public class Test4 {
    public static void main(String[] args) {
        ArrayList a = new ArrayList();
        Map map = new HashMap();
        map.put(100,"Ajit");
        map.put(103,"Ashu");
        map.put(104,"Raj");
        System.out.println(map.containsKey(104) );

    }
}
