package PolyMorphism;

import java.util.Scanner;

public class Instagram {
    Scanner sc = new Scanner(System.in);
    void login(String mobileNumber){
        String otp="";
        for(int i=1;i<=6;i++){
            otp=otp +(int) (Math.random()*10);

        }
        System.out.println("Your otp is : "+otp);
        System.out.println("Enter otp...");
        String userOtp=sc.next();
        if(userOtp.equals(otp)){
            System.out.println("Login Success");
        }
        else {
            System.out.println("Login Failed");
        }
    }

    void login(String username,String password){
        if(username.equals("Ram")&& password.equals("1212")){
            System.out.println("Login Success");
        }
        else{
            System.out.println("Login Failed");
        }
    }

    public static void main(String[] args) {
        Instagram i = new Instagram();
        i.login("9604464849");
        i.login("Ram","1212");
    }
}
