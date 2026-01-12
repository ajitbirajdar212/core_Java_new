package Exception;
class car{
    String brand;
    int speed;
    void setDetails(String b, int s){
        brand= b;
        speed = s;

    }
    void printDetails(){
        System.out.println("Brand: "+brand);
        System.out.println("speed: "+speed);
    }
}
public class main {
    public static void main(String[] args) {
        car c = new car();
        c.printDetails();
    }
}
