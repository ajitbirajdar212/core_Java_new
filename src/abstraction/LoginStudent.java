package abstraction;

public class LoginStudent extends Student{
    @Override
    void loginStudent(int id){
        if(id == 12){
            System.out.println("Login Success");
        }

    }

    public static void main(String[] args) {
        LoginStudent login = new LoginStudent();
        login.loginStudent(12);
    }

    @Override
    void calculateSalary() {

    }

    @Override
    public void register() {

    }

    @Override
    public void check() {

    }
}
