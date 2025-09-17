package Static;

public class Example1 {
    int counter;
    static int flagIncrement;
    public void operation(){
        for(int i=1;i<=3;i++){
            counter++;
            flagIncrement++;
            System.out.println("normal Var="+counter+","+"static variable"+flagIncrement);
        }
    }
    public static void main(String[] args) {
        Example1 o1 = new Example1();
        Example1 o2 = new Example1();
        o1.operation();
        o2.operation();

    }


}
