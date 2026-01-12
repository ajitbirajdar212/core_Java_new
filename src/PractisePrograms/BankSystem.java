package PractisePrograms;

public class BankSystem {
    int balance=10000;
    void credit(int amount){
        balance = balance + amount;
        System.out.println("Credited : "+ amount);
        System.out.println("Balance : " + balance);
    }
    void debit(int amount){
        if(amount <= balance){
            balance = balance - amount;
            System.out.println("Debited "+ amount);
        }
        else{
            System.out.println("Insufficient balance");
        }

    }

    public static void main(String[] args) {
        BankSystem b = new BankSystem();
        b.credit(500);
        b.debit(15000);

    }

}
