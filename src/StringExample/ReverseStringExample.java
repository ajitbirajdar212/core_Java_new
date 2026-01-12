package StringExample;

public class ReverseStringExample {
    void Operation(){
        String str = "Ajit Birajdar";
        String rev ="";

        for(int i = str.length()-1;i>=0;i--){
            rev = rev+str.charAt(i);

        }
        System.out.println(rev);

    }

    public static void main(String[] args) {
        ReverseStringExample r1 = new ReverseStringExample();
        r1.Operation();
    }
}
