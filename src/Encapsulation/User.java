package Encapsulation;

public class User {
    public int age;
    private String username;
    private String password;
    private String email;

    public User(String ajit, int i) {
    }

    public String getUsername()
    {
        return username;
    }
    public void setUsername(String username) {
        if(password.equals("1212")) {
            this.username =username;
        }
        else{
            this.username="Password incorrect";
        }
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email) {
        this.email = email;

    }
}
