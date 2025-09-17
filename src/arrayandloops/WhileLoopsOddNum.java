package arrayandloops;

public class WhileLoopsOddNum {
    public static void main(String[] args) {


        int i = 1;
        int sum =0;


        while (i <= 10) {
            if (i % 2 != 0) {
                sum += i;


                System.out.println("1 to 10 numebrs of odd numbers " +sum);

            }
            i++;


        }
    }

}
