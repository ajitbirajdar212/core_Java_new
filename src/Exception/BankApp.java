package Exception;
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
    public void Deposit(double amount){
        balance = balance+amount;
        System.out.println("You have deposited "+amount+"rs and now balance is "+balance+"rs.");
    }
    public void withdraw(double amount)
    {
        balance = balance - amount;
        System.out.println("you have withdraw "+amount+"rs and now balance is "+balance+"rs.");


    }

}

public class BankApp {
    public static void main(String[] args) {
        Account a = new Account();
        a.setAccountHolder("Ajit");
        a.Deposit(5000);
        a.withdraw(2000);
    }
}
