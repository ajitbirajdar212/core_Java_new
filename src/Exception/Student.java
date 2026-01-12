package Exception;

public class Student {
    int age;
    String name;

    public Student(int age, String name) {
        super();
        this.age = age;
        this.name = name;
    }

    public void registerForCourse() {
        if (age < 18) {
            throw new UnderAgeException(name + "  Your age is under 18 So you cant endroll Course");
        }
        else{
            System.out.println(name + " Successfully endrolled for course");
        }
    }

    class UnderAgeException extends RuntimeException {
        public UnderAgeException(String msg) {
            super(msg);
        }


    }

    public static void main(String[] args) {
        Student s1 = new Student(28, " Ajit");
        s1.registerForCourse();
        Student s2  = new Student(17,"Deepak");
        try {
            s2.registerForCourse();
        }catch(UnderAgeException e){
            System.out.println(e.getMessage());
        }
    }
}