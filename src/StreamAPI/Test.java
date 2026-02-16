package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6};
        Arrays.stream(arr).forEach(System.out::println);
        System.out.println("-----------");
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        list.stream().forEach(System.out::println);
        System.out.println("-----------------------");

        Stream.of(10,20,30).forEach(System.out::println);

    }
}
