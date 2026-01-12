package Collection;

import java.util.ArrayList;

class Employee1{
    int eid;
    String name;
    int age;
    public Employee1(int eid ,String name,int age){
        super();
        this.eid = eid;
        this.name = name;
        this.age = age;

    }

}
public class CustomArrayList {
    public static void main(String[] args) {
      Employee1 e1 = new Employee1 (101,"Ajit",28);
      Employee1 e2 = new Employee1(100,"Suraj",25);
      Employee1 e3 = new Employee1(100,"Suraj",29);
       ArrayList<Employee1> ei =new ArrayList<Employee1>();
       ei.add(e1);
       ei.add(e2);
       ei.add(e3);
       for(Employee1 e:ei){
           System.out.println(e.eid+" "+e.name+" "+e.age);
       }
    }


    }

