package Exception;

import java.io.FileWriter;
import java.io.IOException;

public class FileDemo1 {
    public static void main(String[] args) {
        int a = 100, b= 200;
        int numbers []= {10,20,30,40,50,60};
        try{
            FileWriter fw = new FileWriter("F:\\javatest\\Ajit.txt",true);
            for(int i= 0;i< numbers.length;++i){
                fw.write("\nMy Array is : "+numbers[i]);
                fw.flush();
                System.out.println("Data written");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
