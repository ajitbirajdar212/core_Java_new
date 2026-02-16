package StreamAPI;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamObject {
    public static void main(String[] args) {
        Stream<Object> emptyStream = Stream.empty();
        String names[] = {"Durgesh","Ajit","Ashish","Rahul"};
        Stream<String> stream1 = Stream.of(names);
        stream1.forEach(e ->{
            System.out.println(e);
        });
        Stream<Object>streamBuilder = Stream.builder().build();

        IntStream stream = Arrays.stream (new int[]{2,4,65,3,364});
        stream.forEach(e ->{
            System.out.println(e);
        });

    }
}
