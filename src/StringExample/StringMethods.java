package StringExample;

public class StringMethods {
    public static void main(String[] args) {
        String name = "  Java Programming";
        String name2 = " Hello Java";
       System.out.println(name.length());
        System.out.println(name.charAt(15));
        System.out.println(name.indexOf('P'));
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.equals(name2));
        System.out.println(name.equalsIgnoreCase(name2));
        System.out.println(name.compareTo(name2));
        System.out.println(name.contains( "Ajit"));
        System.out.println(name.concat(" Ajit"));
        System.out.println(name.trim());
        char[] c =  name.toCharArray();
        int count = 0;
        for(int i = 0; i< c.length;i++){
            if(c[i]=='a' || c[i]=='e' || c[i]=='i' || c[i]== 'o' || c[i]=='u')
            {
                //count++;
                System.out.println("vowel: "+c[i]+" present index of : "+i);
            }
        }
        System.out.println("Total vowels in string :" +count);
    }
}
