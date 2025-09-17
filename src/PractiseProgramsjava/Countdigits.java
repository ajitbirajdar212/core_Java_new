package PractiseProgramsjava;

import java.util.Scanner;

public class Countdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int count = 0;
        int sum = 0;
        int temp = num;
        while(temp !=0){
            int digit = temp%10;
            sum = sum+digit;
            temp  = temp/10;
            count++;

        }

        System.out.println("Number of digits in" + num + " = " + count);
        System.out.println("sum of digits = " +sum);
    }

}
