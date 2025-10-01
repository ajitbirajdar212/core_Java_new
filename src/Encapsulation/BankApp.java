package Encapsulation;
class Account{

    private String accountHolder;
    private double balance;

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit( double amount){
        balance = balance + amount;
        System.out.println("you have deposited "+amount+" rs and now balance is "+balance+" rs.");

    }
    public void withdraw(double amount){
        balance = balance - amount;
        System.out.println("you have withdraw "+amount+"rs and now balance is "+balance);

    }
}
public class BankApp {
    public static void main(String[] args) {
        Account account = new Account();
        account.setAccountHolder("Ajit");
        account.deposit(10000);
        account.withdraw(5000);


    }
}
