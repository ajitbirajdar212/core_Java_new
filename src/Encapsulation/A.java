package Encapsulation;
class Test2{
    private String name;
        public void setName(String A){
            name=A;
        }

    public String getName() {
        return name;
    }
}

public class A {
    public static void main(String[] args) {
        Test2 obj = new Test2();
        obj.setName("Ajit");
        System.out.println(obj.getName());
    }
}

