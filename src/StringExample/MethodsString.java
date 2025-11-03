package StringExample;

import java.util.Arrays;

import static java.awt.SystemColor.text;

public class MethodsString {
    public static void main(String[] args) {
        String str1 = "Hello World";
        String str2 = " Java program ";
        String str3 = "hello World";

      //  length()
        System.out.println("Length of str1:" + str1.length());

       // charAt()
        System.out.println("character of index 4" +str1.charAt(4));

        // subString()
        System.out.println("Substring(0,5):" +str1.substring(0,5));

        //equals()
        System.out.println("str1 equals str3: "+str1.equals(str3));

        //equalsIgnoreCase
        System.out.println("str1 equalsIgnoreCase :"+str1.equalsIgnoreCase(str3));

        //CompareTo()
        System.out.println("CompareTo: " + str1.compareTo(str3));

        //toUpperCase()
        System.out.println("Uppercase: " + str1.toUpperCase());

        // toLowerCase()
        System.out.println("Lowercase: " + str1.toLowerCase());


        //  trim()
        System.out.println("Trimmed: '" + str2.trim() + "'");

        // startsWith()
        System.out.println("Starts with 'He': " + str1.startsWith("He"));

        //  endsWith()
        System.out.println("Ends with 'ld': " + str1.endsWith("ld"));

        //  contains()
        System.out.println("Contains 'World': " + str1.contains("World"));

        //  indexOf()
        System.out.println("Index of 'o': " + str1.indexOf('o'));

        //  lastIndexOf()
        System.out.println("Last index of 'o': " + str1.lastIndexOf('o'));

        //  replace()
        System.out.println("Replace 'World' with 'Java': " + str1.replace("World", "Java"));
        // concat()
        System.out.println("Concatenation: " + str1.concat(" - " + "Welcome!"));

        //isEmpty()
        String emptyStr = "";
        System.out.println("Is emptyStr empty? " + emptyStr.isEmpty());

        // join()
        String joined = String.join(" - ", "Java", "Python", "C++");
        System.out.println("Joined string: " + joined);

        //split()
        String[] words = str1.split(" ");
        System.out.println("Split words:");
        for (String h : words) {
            System.out.println(h);
        }

    }
}
