package StreamAPI;

public class Main1 {
    public static void main(String[] args) {
  //      Test1 t1=()->{
   //         System.out.println("Add method");
   //     };
  //      t1.add();
       // Test1 t1 = (name)-> System.out.println(name);
     //   t1.getName("Ajit");
        Test1 t1=(name)->name.toUpperCase();
        String name = t1.getName("Ajit");
        System.out.println(name);

    }
}
