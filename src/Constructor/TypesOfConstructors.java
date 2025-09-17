package Constructor;

public class TypesOfConstructors {

    public TypesOfConstructors(){
        System.out.println("this is No-arg");
    }
    public TypesOfConstructors(int age,String name){
        System.out.println("this is parameterized");
    }

    public static void main(String[] args) {
        TypesOfConstructors obj1 = new TypesOfConstructors();
        TypesOfConstructors obj2 = new TypesOfConstructors(25,"Ajit");
    }
}
