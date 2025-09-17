package inheritance;
class shape{
    void draw(){
        System.out.println("Drawing shape..");
    }
}
class Rectangle extends shape{
    void setDimensions(){
        System.out.println("Setting Dimensions of Rectangle..");
    }
}
class box extends Rectangle{
    void volume(){
        System.out.println("Calculating Volume of box..");
    }
}

public class ShapeTest {
    public static void main(String[] args) {
        box b = new box();
        b.draw();
        b.setDimensions();
        b.volume();

    }
}
