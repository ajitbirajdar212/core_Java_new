package inheritance;
class Company{
    void companyName(){
        System.out.println("company name: +Google");
    }
}
class Employee extends Company{
    void work(){
        System.out.println("Employee is working..");
    }
}

public class SingleInheritance3 {
    public static void main(String[] args) {
        Employee oo = new Employee();
        oo.work();
        oo.companyName();

    }
}
