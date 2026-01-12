package Exception;

public class Example {
    public void test() {

        System.out.println("Ajit");
        try{
            int b[]= new int[5];
            b[4]=10;
            int a = 10/0;

        }catch(ArithmeticException e){
            System.out.println(e);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("rest of all code");

    }

    public static void main(String[] args) {
        Example obj= new Example();
        obj.test();
    }
}
