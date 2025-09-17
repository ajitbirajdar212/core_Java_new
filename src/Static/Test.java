package Static;

public class Test extends Instagram{
    @Override
    void login(String username, String password) {
        if(username.equals("Ajit")&& password.equals("1212")){
            System.out.println("Login Success");
        }
        else{
            System.out.println("Login fail");
        }
    }
}
