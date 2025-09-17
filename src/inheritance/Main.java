package inheritance;
class Studentt{
    int rollNo;
    static String SchoolName;
    String name;
    String address;
    int age;
    String MobileNo;
    double marks;
    String email;
    String dateOfBirth;


    public Studentt(int rollNo,String name,String address,int age,String mobileNo,double marks,String email,String dateOfBirth ) {
        this.rollNo = rollNo;
        this.name = name;
        this.address = address;
        this.age = age;
        this.MobileNo= mobileNo;
        this.marks= marks;
        this.email= email;
        this.dateOfBirth= dateOfBirth;
    }

    void study(){
        System.out.println("Student is doing study");

    }
    void result(){
        char grade;
        if(marks>90){
            grade='A';
            System.out.println(grade);
        }
        else if(marks>90 && marks>70){
            grade='B';
            System.out.println(grade);

        }
        else if (marks<70 && marks>50){
            grade='C';
            System.out.println(grade);

        }
        else{
            System.out.println("Fail");

        }



    }

}
class CollegeStudent extends Studentt{


    String university;
    String Course;
    String prnNo;
    String faculty;
    int studentid;
    String department;
    String branch;
    double fees;
    double cgpa;
    String currentYear;
    public CollegeStudent(int rollNo,String name,String address,int age,String mobileNo,double marks,String email,String dateOfBirth) {
        super(rollNo, name, address, age, mobileNo, marks, email, dateOfBirth);
    }

    @Override
    public String toString() {
        return "CollegeStudent{" +
                "university='" + university + '\'' +
                ", Course='" + Course + '\'' +
                ", prnNo='" + prnNo + '\'' +
                ", faculty='" + faculty + '\'' +
                ", studentid=" + studentid +
                ", department='" + department + '\'' +
                ", branch='" + branch + '\'' +
                ", fees=" + fees +
                ", cgpa=" + cgpa +
                ", currentYear='" + currentYear + '\'' +
                '}';
    }

    void placements(){
        if(cgpa>9){
            System.out.println("Eligible for Placements");
        }
    }


}
public class Main {
    public static void main(String[] args) {
        CollegeStudent Ajit=new CollegeStudent(100,"Ajit","Pune",27,"9604464849",80,"ajitbirajdar1@gmail.com","17-07-1998");
        System.out.println("ajit");
    }
}
