package Constructor;
class Student{
    int id;
    int age;
    Student(int id,int age){
        this.id = id;
        this.age = age;
        System.out.println("Parameterized Condtructor");
    }
    Student(){
        System.out.println("Default Constructor");
    }
}
public class ConstructorDemo {
    public static void main(String[] args) {
        Student obj = new Student(5,27);

    }
}
