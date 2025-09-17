package JavaBasicProgramming;

import java.sql.SQLOutput;

public class MoreOnMethodsCalling {
    int addition(int a, int b, int c) {
        return a + b + c;
    }
    void returnNothing(int a, boolean b){
        System.out.println("This method returns nothing");}

    void testMethod(char c, long l, boolean b){
        System.out.println("This method returns nothing and take 3 arguments");
    }

    void dummyMethod(int a, String name){
        System.out.println("Dummy method takes String arguments "+name);


    }
    public static void  main(String[] args){

        MoreOnMethodsCalling obj = new MoreOnMethodsCalling();
        obj.addition(100, 200, 300);
        obj.returnNothing(1000, true);
        obj.testMethod( 'a',99999, false);
        obj.dummyMethod(200, "Java");

    }

}
