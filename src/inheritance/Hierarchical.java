package inheritance;
class person{
  void  displayMode(){
      System.out.println("I am a person");

    }
}
class student12 extends person{
    void study(){
        System.out.println("I am a studying");
    }
}
class Teacher extends person{
    void Teach(){
        System.out.println("I am teaching..");
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        student12 s = new student12();
        s.displayMode();
        s.study();
        Teacher t = new Teacher();
        t.Teach();
        t.displayMode();
    }
}
