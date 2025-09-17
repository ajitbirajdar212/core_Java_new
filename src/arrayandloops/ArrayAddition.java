package arrayandloops;

import java.util.Scanner;

public class ArrayAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] numbers = new int[5];
        int sum = 0;
        System.out.println("enter the 5 numbers");
        for(int i =0;i<5;i++){
            numbers[i] = sc.nextInt();
            sum+= numbers[i];

        }
        System.out.println("sum of array" +sum);
    }
}

