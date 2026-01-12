package Collection;

import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        Vector<String> list = new Vector<String>();
        list.add("Tiger");
        list.add("Lion");
        list.add("Dog");
        list.addElement("Ajit");
        list.addElement("cat");
        list.addElement("Deer");
        System.out.println("The first animal is = "+list.firstElement());
        System.out.println(list);


    }
}
