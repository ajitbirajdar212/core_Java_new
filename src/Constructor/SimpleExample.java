package Constructor;

public class SimpleExample {
    SimpleExample(){
        System.out.println("default");
    }
    SimpleExample(String name){
        System.out.println("parameter name="+name);
    }
    public void add(){
        System.out.println("method");
    }

    public static void main(String[] args) {
        SimpleExample s1= new SimpleExample();
        SimpleExample s2= new SimpleExample("Ajit");
    }

}
