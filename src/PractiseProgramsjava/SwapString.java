package PractiseProgramsjava;

public class SwapString {
    public static void main(String[] args) {
      String A   ="java";
       String B  ="Programming";
        System.out.println("before Swapping " +A+" "+B);
       String temp = A;
       A = B;
       B = temp;
        System.out.println("After Swapping " +A+" "+B);

    }
}
