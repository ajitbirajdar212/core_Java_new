package Collection;
class Operation{
    public static void main(String[] args) {
        Employee e1 = new Employee("Ajit",1,"Pune");
        Employee e2 = new Employee("Pravin",2,"Mumbai");
        Employee e3 = new Employee("Ashish",3,"nasik");
    }
}

 public class Employee {
    String name;
    int id;
    String city;
    Employee(String name, int id, String city){
        this.name=name;
        this.id=id;
        this.city=city;
    }
        public void display(){
            System.out.println("Name"+name+"Id"+id+""+"City"+city);
        }
}
