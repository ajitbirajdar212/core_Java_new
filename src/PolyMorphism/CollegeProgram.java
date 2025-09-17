package PolyMorphism;
class College{
    public void showCourse(){
        System.out.println("college offers general coursess");
    }
    public final void AdmissonRule(){
        System.out.println("All college are rules follow Government Admission rules");
    }
    private void PersonalData(){
        System.out.println("College personal Data");
    }
     static void CollegeType(){
        System.out.println("This is a private College");
    }
}
class engineeringCollege extends College{
    @Override
    public void showCourse(){
        System.out.println("Engineering college offers B tech, M tech");

    }
    static void CollegeType(){
        System.out.println("this is a Enginerring college");
    }
}

public class CollegeProgram {
    public static void main(String[] args) {
        College c= new engineeringCollege();
        c.AdmissonRule();
        c.showCourse();
       // c.PersonalData(); //private can not Override
        c.CollegeType();
    }
}
