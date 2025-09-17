package PolyMorphism;
class Employee{
    void calculateSalary(){
        int hours=8;
        int hourlyRate=200;
        int dailySalary=hourlyRate * hours;
        int monthlySalary = dailySalary * 30;
        System.out.println("Monthly Salary:"+monthlySalary);
    }
}
public class JavaDeveloper extends Employee {
    @Override
    void calculateSalary(){
        int hours= 8;
        int hourlyRate=400;
       int dailySalary= hours * hourlyRate;
       int monthlySalary= dailySalary *  30;
        System.out.println("Java developer monthly Salary " + monthlySalary);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.calculateSalary();
        JavaDeveloper j1= new JavaDeveloper();
        j1.calculateSalary();
    }
}
