package PractiseProgramsjava;

import java.util.Scanner;

public class PowerValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base number");
        int base = sc.nextInt();

        System.out.println("Enter exponent number");
        int exponent = sc.nextInt();
        int result = 1;
        for(int i=1;i<=exponent;i++){
            result = result * base;
        }
        System.out.println(base+ " raised the power "+ exponent + " is " +result);
    }
}
