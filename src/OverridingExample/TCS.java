package OverridingExample;

public class TCS {
    int empID;
    String empName;
    public void add(){
        System.out.println("TCS class");

    }
    public TCS(int empID,String empName){
        this.empID=empID;
        this.empName=empName;
        System.out.println(empID+","+empName);
    }
}
