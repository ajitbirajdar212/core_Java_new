package StreamAPI;


import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;



public class StreamExample  {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,50,75,35,25,20,40);
//
//         Integer minString= list.stream().min((a,b)->Integer.compare(b,a)).get();
//        System.out.println(minString);
        list.forEach(System.out::println);


    }
}
