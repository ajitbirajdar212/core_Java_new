package inheritance;
import java.util.Scanner;
class Students {
    String name;
    int roll;
    void inputStudent(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter name:");
        name = sc .nextLine();
        System.out.println("enter roll no:");
        roll = sc.nextInt();
        }
        void displayStudent(){
            System.out.println("Name : "+name);
            System.out.println("Roll No : "+roll);
        }
    }
class CollegeStudents extends Students{
    String college;

    void inputCollege(){
        Scanner sc = new Scanner(System.in);
        //assc.nextLine();
        System.out.println("enter college name:");
        college =sc.nextLine();
    }
    void displayCollege(){
        System.out.println("College name: " +college);
    }
}
class EngineeringStudents extends CollegeStudents{
    String Branch;
    void inputBranch(){
        Scanner sc = new Scanner(System.in);
        //sc.nextLine();
        System.out.println("enter branch name:");
        Branch = sc.nextLine();

    }
    void displayBranch(){
        System.out.println("Branch name " +Branch);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        EngineeringStudents engstud = new EngineeringStudents();
        engstud.inputStudent();
        engstud.inputBranch();
        engstud.inputCollege();
        System.out.println("\n-----STUDENT DETAILS-------");
        engstud.displayCollege();
        engstud.displayStudent();
        engstud.displayBranch();
    }
}
