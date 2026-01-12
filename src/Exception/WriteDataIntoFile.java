package Exception;
import java.io.File;
import java.io.IOException;

public class WriteDataIntoFile {

     public void writeDataIntoUSerFile(){

             File file = new File("F:\\javatest\\user.txt");

         try{
             file.createNewFile();

         }catch(IOException e){
             e.printStackTrace();
         }
         System.out.println("File Created");

        }

    public static void main(String[] args) {
        WriteDataIntoFile w = new WriteDataIntoFile();
        w.writeDataIntoUSerFile();
    }
    }


