package Encapsulation;

public class App {
    public static void main(String[] args) {
        User user = new User();
       // user.username="Ajit";
       // user.password="1212";
        //user.email="Ajit@gmail.com";
        user.setUsername("Ajit");
        System.out.println(user.getUsername());
        user.setPassword("1212");
        System.out.println(user.getPassword());
        user.setEmail("ajitb@gmail.com");


        System.out.println(user.getEmail());
    }

}
