package inheritance;
import java.util.Scanner;
class Student {
int roll;

String name;
int marks;

void input()
{
    System.out.println("enter roll name & marks");
        }

}

public class Ajit extends Student {
    void display()
    {
        roll= 1; name = "Ajit"; marks= 95;
        System.out.println(roll+" "+name+" "+marks);
    }
    public static void main(String[] args) {
        Ajit r = new Ajit();
        r.input();
        r.display();

    }
}
