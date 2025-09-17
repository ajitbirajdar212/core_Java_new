package inheritance;
class  Animal1{
    void eat(){
        System.out.println("The animal eats foods...");

    }
}
class dog2 extends Animal1{
    void bark(){
        System.out.println("the dog barks..");
    }
}
class puppy extends dog2{
    void weep(){
        System.out.println("The weep puppy...");
    }
}

public class MultiLevelInheritanceExample {
    public static void main(String[] args) {
        puppy p = new puppy();
        p.eat();
        p.bark();
        p.weep();
    }



}
