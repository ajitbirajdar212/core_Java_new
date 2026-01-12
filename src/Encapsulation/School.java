package Encapsulation;
class Student{
    private int rollno = 12;
    private String name = "Bibtya";

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public void setName(String A) {
        this.name = A;
    }

    public int getRollno() {
        return rollno;
    }
    public String getName(){
        return name;
    }
}
class Teacher{
    static Student obj;

    static {
        obj =  new Student();
        System.out.println(obj.getName());
        System.out.println(obj.getRollno());
    }

}
public class School {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("dEEPAK");
        System.out.println(s.getName());
        s.setRollno(50);
        System.out.println(s.getRollno());
        Teacher teacher=new Teacher();

    }
}
