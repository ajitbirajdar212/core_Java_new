package PractiseProgramsjava;

import java.util.Scanner;

public class CheckPrimeNum2 {
    public static void main(String[] args) {
        System.out.println("Enter number for prime");
        Scanner sc= new Scanner(System.in);
        int num = sc.nextInt();
        int count = 0;
//        System.out.println("number is "+num);
        //checking number for prime
        for (int i=1; i<=num;i++)
        {
            if(num%i==0)
            {
                count++;
            }
        }

        //check the final outcome
        if(count==2)
        {
            System.out.println(num+" is Prime");
        }
        else
        {
            System.out.println(num+" is not prime");
        }
    }
}
