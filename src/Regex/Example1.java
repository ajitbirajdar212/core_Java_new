package Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Example1 {
    public static void main(String[] args) {
       // String regex ="a";
       Pattern obj= Pattern.compile("a");
      Matcher matcher= obj.matcher("a");
      boolean matches=matcher.matches();
        System.out.println("result:" + matches);
    }
}
