package arrayandloops;

import java.util.Scanner;

public class EvenOdd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements");
        int size = sc.nextInt();
        int[] numbers = new int[size];
        System.out.println("enter" +size +"numbers");
        for(int i = 0;i < size;i++){
            numbers[i] = sc.nextInt();
        }
        int evenCount = 0, oddCount = 0;
        for(int num : numbers){
            if(num%2 == 0)
                evenCount++;
                else
                    oddCount++;
            }
            System.out.println("total even numbers" + evenCount);
            System.out.println("total odd numbers" + oddCount);
        }

}
