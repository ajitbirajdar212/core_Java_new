package Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class EmployeeDetails{
    private int id;
    private String fName;
    private String lName;
    private String department;

    public EmployeeDetails(){}

    public EmployeeDetails(int id,String fName,String lName,String department){
        this.id = id;
        this.fName = fName;
        this.lName = lName;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "EmployeeDetails{" +
                "id=" + id +
                ", fName='" + fName + '\'' +
                ", lName='" + lName + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
class FNameComparator implements Comparator<EmployeeDetails>{
    @Override
    public int compare(EmployeeDetails e1,EmployeeDetails e2){
        return e1.getfName().compareTo(e2.getfName());
    }

}
class DepartmentComparator implements Comparator<EmployeeDetails>{
    @Override
    public int compare(EmployeeDetails e1 , EmployeeDetails e2){
        return e1.getDepartment().compareTo(e2.getDepartment());
    }
}

public class ComparatorExample {
    public static void main(String[] args) {
        EmployeeDetails raj = new EmployeeDetails(3,"Raj","Patil","Computer");
        EmployeeDetails avi = new EmployeeDetails(1,"Avi","Patil","Mca");
        EmployeeDetails rohit = new EmployeeDetails(4,"Rohit","Patil","Mechanical");
        EmployeeDetails ajit = new EmployeeDetails(2,"Ajit","Patil","Bca");
        List<EmployeeDetails> eList = new ArrayList<>();
        eList.add(raj);
        eList.add(avi);
        eList.add(rohit);
        eList.add(ajit);
        System.out.println("Before sorting "+eList);
        FNameComparator fNameComparator = new FNameComparator();
        Collections.sort(eList,fNameComparator);
        System.out.println("After sorting "+eList);
        DepartmentComparator departmentComparator = new DepartmentComparator();
        Collections.sort(eList,departmentComparator);



    }


}
