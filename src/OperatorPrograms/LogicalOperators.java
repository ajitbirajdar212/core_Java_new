package OperatorPrograms;

public class LogicalOperators {
    public static void main(String[] args) {
        int a =100;
        int b =200;
        int c =300;


        boolean logicalAnd =(a > b) &&  (b < c);
        System.out.println("check logical And "+logicalAnd);


        boolean logicalOr = (a>b) || (b>c);
        System.out.println("check logical Or "+logicalOr);


        boolean logicalNot = !((a>b) || (b>c));
        System.out.println("check logical Not "+logicalNot);

        boolean logicalNot1 = !((a<b)) || (b<c);
        System.out.println("check logical Not1 "+logicalNot1);

    }
}
