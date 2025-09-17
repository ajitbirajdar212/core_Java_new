package Constructor;
class PrivateParentConstructor{
    PrivateParentConstructor(){
        System.out.println("Parent class Constructor");
    }
}


public class ParentClassPrivateConstructor extends PrivateParentConstructor{
    ParentClassPrivateConstructor(){
        System.out.println("Child class Constructor");
    }

    public static void main(String[] args) {
        PrivateParentConstructor parent = new PrivateParentConstructor();
    }
}
