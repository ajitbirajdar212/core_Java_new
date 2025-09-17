package Encapsulation;

public class test {
   private int rollNo;
   private String name;
   public void setName(String name){
       this.name= name;

   }
   public String getName(){
       return name;
   }
   public int getRollNo(){
       return 10;
   }
   public void setRollNo(int rollNo){
       this.rollNo = rollNo;
   }


    public static void main(String[] args) {
       test t1 = new test();
       t1.setRollNo(10);
       int rollNo= t1.getRollNo();
       t1.setName("Ajit");
        System.out.println(rollNo+","+t1.getName());

    }
}
