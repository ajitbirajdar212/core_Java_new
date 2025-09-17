package PolyMorphism;
class Father{
    void BankBalance(){
        System.out.println("1 lakh");

    }

}
public class Son extends Father{
    @Override
    void BankBalance(){
        System.out.println("10 lakh");

    }

    public static void main(String[] args) {
        Son son=new Son();
        son.BankBalance();
    }
}
