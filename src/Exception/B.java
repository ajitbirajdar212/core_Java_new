package Exception;

public class B {
    public void checkAge(int Age) throws InvalidAgeException{
        if (Age <21){
            throw new InvalidAgeException("not eligible");

        }else{
            System.out.println("This age is eligible");
        }


    }
class InvalidAgeException extends Exception{
        public InvalidAgeException(String value){
            super (value);
        }

}
    public static void main(String[] args) {
        B obj = new B();
        try{
            obj.checkAge(20 );
        }catch(InvalidAgeException e){
            e.printStackTrace();
        }

    }
}
