package Encapsulation;

public class Test1 {
  private  int rollNo;
    public int getRollNo(){
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;
    }

    public static void main(String[] args) {
        Test1 p = new Test1();
        p.setRollNo(10);
        System.out.println(p.getRollNo());

    }
}
