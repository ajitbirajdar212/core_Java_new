package Static;

public class Employee {
    static String companyName;
    int id;
    String name;
    double Salary;

    public Employee(int id,String name ){
        super();
        this.id = id;
        this.name= name;
        this.Salary= Salary;

        System.out.println("=======================");

    }
    void display(){
        System.out.println(companyName);
        System.out.println("ID : "+id );
        System.out.println("Name : "+name);
        calculateSalary();
    }
    static void calculateSalary(){
        double dailySalary = 600;
        double monthly = dailySalary * 30;
        System.out.println("Monthly Salary " +monthly);
    }

    public static void main(String[] args) {
        companyName = "Infosys";
        Employee e1 = new Employee(1,"Ajit");
        e1.display();
        Employee e2 = new Employee(2,"Shyam");
        e2.display();

        Employee e3 = new Employee(3,"Deepak");
        e3.display();
    }

}
