package Constructor;

public class Employee {

    Employee(){
        System.out.println("0 param");

    }
    Employee(int i){
        System.out.println("1 param");

    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(10);
    }
}
