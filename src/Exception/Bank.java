package Exception;

public class Bank {
    double balance;

    public Bank() {
        balance = 5000;

    }

    public void withdraw(double amount)  {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdraw Successful : Remaining balance : " + balance);
        } else {
            throw new InsufficientBalanceException("Balance is low  your Account");
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        try {

            bank.withdraw(10000);
        } catch (InsufficientBalanceException i) {
            System.out.println(i.getMessage());
        }
    }

}
