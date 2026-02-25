package StreamAPI;

import java.util.List;

public class StreamMain {
    public static void main(String[] args) {
       List<Integer> integers= List.of(25,5785,85,64,8524,74,51);
        System.out.println(integers);

        integers.stream().forEach(e->{
            System.out.println(e);
        });
    }
}
