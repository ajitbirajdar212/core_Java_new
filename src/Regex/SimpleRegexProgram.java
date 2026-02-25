package Regex;
import java.util.Scanner;

public class SimpleRegexProgram {

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // Indian Mobile
            System.out.print("Enter Indian Mobile: ");
            String indianMobile = sc.nextLine();

            if (indianMobile.matches("^(\\+91|91)?[6-9]\\d{9}$"))
                System.out.println("Valid Indian Mobile");
            else
                System.out.println("Invalid Indian Mobile");


            // US Mobile
            System.out.print("\nEnter US Mobile: ");
            String usMobile = sc.nextLine();

            if (usMobile.matches("^(\\+1)?\\d{10}$"))
                System.out.println("Valid US Mobile");
            else
                System.out.println("Invalid US Mobile");


            // Email
            System.out.print("\nEnter Email ID: ");
            String email = sc.nextLine();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
                System.out.println("Valid Email");
            else
                System.out.println("Invalid Email");



            System.out.print("\nEnter Indian Amount (₹1000.50): ");
            String inr = sc.nextLine();

            if (inr.matches("^₹?\\d+(\\.\\d{1,2})?$"))
                System.out.println("Valid Indian Currency");
            else
                System.out.println("Invalid Indian Currency");


            // US Currency
            System.out.print("\nEnter US Amount ($1000): ");
            String usd = sc.nextLine();

            if (usd.matches("^\\$?\\d+(\\.\\d{2})?$"))
                System.out.println("Valid US Currency");
            else
                System.out.println("Invalid US Currency");

        }
    }

