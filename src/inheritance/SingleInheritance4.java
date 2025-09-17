package inheritance;
class Account{
    void accountType(){
        System.out.println("This is bank account..");
    }
}
class SavingAccount extends Account{
    void interestRate(){
        System.out.println("Interest rate is 4%");
    }
}


public class SingleInheritance4 {
    public static void main(String[] args) {
        SavingAccount pp = new SavingAccount();
        pp. interestRate();
        pp.accountType();
    }
}
