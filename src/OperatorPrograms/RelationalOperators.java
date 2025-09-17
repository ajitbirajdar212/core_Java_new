package OperatorPrograms;

public class RelationalOperators {

    public static void main(String[] args) {

        int a = 100;
        int b = 200;

        boolean checkEquality = (a ==b);
        System.out.println("check equality + "+checkEquality);


        boolean checkNotEquality = (a !=b);
        System.out.println("check not equality + "+checkNotEquality);


        int  c =1000;
        int d =1000;

        boolean checkLessThan =(c < d);
        System.out.println("check less than + "+checkLessThan);


        boolean checkLessThanEqual = (c <=d);
        System.out.println("check less than equal + "+checkLessThanEqual);


        int e = 1000;
        int f = 1000;
        boolean greaterThan =(e > f);
        System.out.println("check grater than + "+greaterThan);


        boolean greaterThanEqual = (e >=f);
        System.out.println("check greater than equal + "+greaterThanEqual);

    }
}
