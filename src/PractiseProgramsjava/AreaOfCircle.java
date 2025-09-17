package PractiseProgramsjava;
import java.util.Scanner;
public class AreaOfCircle {
    public static void main(String[] args) {
        double radius, area;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius of the circle");
        radius = sc.nextDouble();
        area = Math.PI*radius*radius;
        System.out.println("Area of the circle is " +area);
    }
}
