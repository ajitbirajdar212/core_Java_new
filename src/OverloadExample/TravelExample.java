package OverloadExample;

public class TravelExample {
    public void travel(String vehicle,int count){
        System.out.println(count +" man travel by " + vehicle);
    }
    public void travel(String vehicle,int count,String product) {
        System.out.println(count + " man travel by " + vehicle+ " with products= " +product);
    }
    public static void main(String[] args) {
        TravelExample t1= new TravelExample();
        t1.travel("car", 2);
        t1.travel("train", 100, "mobile");


    }
}
