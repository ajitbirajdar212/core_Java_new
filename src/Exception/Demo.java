package Exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
       /* System.out.println("Ajit");
        System.out.println(10+10);
        System.out.println("Hello");
        System.out.println(10/0);
        System.out.println("Good Morning");
        System.out.println("Welcome"); */
        /*Scanner sc = new Scanner (System.in);
        System.out.println("Enter Age: ");
        try {
            int age = sc.nextInt();
            System.out.println("Your Age : " + age);
        }
        catch(InputMismatchException i){
            System.out.println("Enter Valid age...");*/
        int arr[] = {2, 3, 5, 6, 8};
        try {
          //  System.out.println(arr[8]);
           // System.out.println(1 / 0);
            String name = null;
            System.out.println(name.length());
        } catch (ArrayIndexOutOfBoundsException i) {
            System.out.println("No index of 10th present in Array");
        }catch(ArithmeticException i){
            System.out.println("Dont divide with zero");
        }catch(NullPointerException n){
            System.out.println("on null you can not call");
        }

        }
    }