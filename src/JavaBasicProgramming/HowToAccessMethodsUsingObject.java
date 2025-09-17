package JavaBasicProgramming;

public class HowToAccessMethodsUsingObject {
    int age = 100;
    String name ="Java";
      int addition(int a, int b){
          int c = a+b;
          return c;

      }
      void test(){
          System.out.println("Test method of a class");
      }
      void show() {
          System.out.println("Show method");
      }
      public static void main(String[]args){
          HowToAccessMethodsUsingObject obj = new HowToAccessMethodsUsingObject();


          System.out.println("Access variable a using objects "+obj.age);
          System.out.println("Access name variable using object "+obj.name);
          obj.test();
          obj.show();


      }
}
