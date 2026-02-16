package StreamAPI;

import AccessModifiers.Student;

public class Ajit {
   String getName(String name){
    return name;

    }
    String[] getNames(String [] names){
        return names;

    }
    Students[] getStudents() {
        Students[] students = new Students[5];
        Students s1 = new Students(1, "Ashu", 80);
        Students s2 = new Students(2, "Raj", 82);
        Students s3 = new Students(3, "pradip", 70);
        Students s4 = new Students(4, "vaishu", 60);
        Students s5 = new Students(5, "prajuu", 50);

        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        students[3] = s4;
        students[4] = s5;
        return students;

    }

    public static void main(String[] args) {
        Ajit ajit = new Ajit();
        Students[] students = ajit.getStudents();
        for(Students student : students){
            System.out.println(students);
        }
        Students[] student = ajit.getStudents();
        System.out.println(Student.id);
        System.out.println(Student.name);
        System.out.println(Student.marks);


    }
}
