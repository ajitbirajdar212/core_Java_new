package StreamAPI;


import java.util.List;
import java.util.stream.Collectors;

public class Methods {
    public static void main(String[] args) {
        List<String> names = List.of("Ajit","rahul","Ashish","Rushi","Sumit");
        List<String> newNames = names.stream().filter(e->e.startsWith("A")).collect(Collectors.toList());
        System.out.println(newNames);

        List<Integer> numbers = List.of(23,5,6,55,51,5);
      List<Integer>newNumbers=  numbers.stream().map(i->i*i).collect(Collectors.toList());
        System.out.println(newNumbers);

    }
}
