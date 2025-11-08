package StringExample;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Ajit";
        String rev = "";
        for(int i = str.length()-1;i>=0;i--){
            rev = rev + str.charAt(i);
        }
        System.out.println("original:" +str);
        System.out.println("reversed:" +rev);
    }
}
