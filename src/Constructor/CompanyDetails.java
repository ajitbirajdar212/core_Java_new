package Constructor;

public class CompanyDetails {
    int companyCount=3;
    public  CompanyDetails(){

        System.out.println("Parent class - default Constructor");
    }
    public CompanyDetails(int companyCount) {
        System.out.println("Parent class - Parameter constructor");
    }
    CompanyDetails(int b,int a){
        this.CompanyList();
        int c=a+b;
        System.out.println("add of two no="+c);
    }

    public void CompanyList(){
        System.out.println("Company Class Infosys,IBM,TCS");
            }

    public static void main(String[] args) {
        CompanyDetails obj1= new CompanyDetails();
        CompanyDetails obj2= new CompanyDetails(3);
        CompanyDetails obj3= new CompanyDetails(5,4);
    }
}
