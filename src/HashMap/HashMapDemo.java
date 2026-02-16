package HashMap;

import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String,String> map = new HashMap<String,String>();
        map.put("Ajit","java developer");
        map.put("Rohit","Ui developer");
        map.put("Ashish","Sql developer");
        map.put("Ajit","java trainer");
        System.out.println(map);
        System.out.println(map.keySet());
        System.out.println(map.values());


    }
}
