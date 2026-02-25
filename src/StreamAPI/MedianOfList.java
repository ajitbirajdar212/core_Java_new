package StreamAPI;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.IntStream;

public class MedianOfList {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,2,8,5,6,7);

        int size = numbers.size();
        double median = numbers.stream().sorted()
                .skip((size-1)/2)
                .limit(size%2 ==0 ?2:1).mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println("Median :" + median);


    }
}
