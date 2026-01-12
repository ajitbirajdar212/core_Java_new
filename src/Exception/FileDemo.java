package Exception;

import java.io.File;
import java.io.IOException;

public class FileDemo {
    public static void main(String[] args) {
        File file = new File("F:\\javatest\\Ajit.txt");
        try {
            file.createNewFile();
        }catch(IOException e){
            e.printStackTrace();
        }
        System.out.println("File created");

    }
}
