package arrayandloops;
import java.util.Scanner;

public class NaturalNumbersSum {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);


        System.out.println("Input Number :");

        int n = Sc.nextInt();

        int sum = 0;
        System.out.println("The first n Natural numbers are :");

        for( int i=1; i< n; i++){
            System.out.println(i);
            sum += i;
            sum=sum+i;

        }
        System.out.println("The sum of natural numbers n terms :");
            System.out.println(sum);



    }


}
