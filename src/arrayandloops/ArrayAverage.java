package arrayandloops;

import java.util.Scanner;

public class ArrayAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numbers[] = new int[5];
        int sum =0;

        System.out.println("enter 5 elements");
        for(int i =0;i<5;i++){
            numbers[i] = sc.nextInt();
            sum+= numbers[i];
        }
        double average = sum/5.0;
        System.out.println("Average of elements" +average);
    }
}
