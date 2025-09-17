package arrayandloops;
import java.util.Scanner;

public class CompareFloats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("input first floating point number...");
        double num1 = sc.nextDouble();

        System.out.println("input second floating point number..");
        double num2 = sc.nextDouble();

        num1=Math.round(num1 *1000);
        num2=Math.round(num2 *1000);

        if(num1 ==num2){
            System.out.println("they are the same up to three decimal places...");
        }else {
            System.out.println("they are different...");

        }

    }
}
