package StringExample;

public class PalindromeString {
    public static void main(String[] args) {
        String str = "teacher";
        String rev = "";
        for(int i = str.length()-1;i>=0;i--){
            rev = rev + str.charAt(i);

        }
        if (str.equalsIgnoreCase(rev)){
            System.out.println(str + " is a palindrome");
        }else{
            System.out.println(str + " is not palindrome");
        }
    }
}
