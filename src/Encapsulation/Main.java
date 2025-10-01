package Encapsulation;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;
    private String branchName;
    private String ifscCode;

    public void setAccountNumber(String accountNumber){
        this.accountNumber= accountNumber;
    }
    public void setAccountHolderName(String accountHolderName){
        this.accountHolderName= accountHolderName;
    }
    public void setaccountType(String accountType){
        this.accountType= accountType;

    }
    public void setBalance(double balance) {
        if(balance >=0)
            this.balance = balance;
    }
    public void setbranchName(String branchName){
        this.branchName = branchName;

    }
    public void setIfscCode(String ifscCode){
        this.ifscCode = ifscCode;
    }
    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name :" + accountHolderName);
        System.out.println("Account Type:" + accountType);
        System.out.println("Balance" + balance);
        System.out.println("Branch:" + branchName);
        System.out.println("IFSC:" + ifscCode);
        System.out.println("---------------");
    }

}


public class Main{
    public static void main(String[] args) {
        BankAccount o1 = new BankAccount();
        o1.setAccountNumber("ACC100");
        o1.setAccountHolderName("Ajit");
        o1.setaccountType("saving");
        o1.setBalance(500000);
        o1.setbranchName("Pune");
        o1.setIfscCode("IFSC0010");

        BankAccount o2 = new BankAccount();
        o2.setAccountNumber("ACC101");
        o2.setAccountHolderName("Nikhil");
        o2.setaccountType("saving");
        o2.setBalance(50000);
        o2.setbranchName("Koral");
        o2.setIfscCode("IFSC5454");

        BankAccount o3 = new BankAccount();
        o3.setAccountNumber("ACC1");
        o3.setAccountHolderName("Pravin");
        o3.setaccountType("saving");
        o3.setBalance(10000);
        o3.setbranchName("Pune");
        o3.setIfscCode("IFSC0054");

        BankAccount o4 = new BankAccount();
        o4.setAccountNumber("ACC105");
        o4.setAccountHolderName("Ashish");
        o4.setaccountType("saving");
        o4.setBalance(700000);
        o4.setbranchName("PUNE");
        o4.setIfscCode("IFSC00S");

        BankAccount o5 = new BankAccount();
        o5.setAccountNumber("ACC100");
        o5.setAccountHolderName("JAGDISH");
        o5.setaccountType("saving");
        o5.setBalance(5000000);
        o5.setbranchName("Pune");
        o5.setIfscCode("IFSC001S");

        BankAccount o6 = new BankAccount();
        o6.setAccountNumber("ACC100");
        o6.setAccountHolderName("Rupali");
        o6.setaccountType("saving");
        o6.setBalance(5000000);
        o6.setbranchName("Pune");
        o6.setIfscCode("IFSC00S10");

        BankAccount o7 = new BankAccount();
        o7.setAccountNumber("ACC100");
        o7.setAccountHolderName("Ajit");
        o7.setaccountType("saving");
        o7.setBalance(500000);
        o7.setbranchName("Pune");
        o7.setIfscCode("IFSC0010");

        BankAccount o8 = new BankAccount();
        o8.setAccountNumber("ACC100");
        o8.setAccountHolderName("Ajit");
        o8.setaccountType("saving");
        o8.setBalance(500000);
        o8.setbranchName("Pune");
        o8.setIfscCode("IFSC0010");

        BankAccount o9 = new BankAccount();
        o9.setAccountNumber("ACC100");
        o9.setAccountHolderName("Ajit");
        o9.setaccountType("saving");
        o9.setBalance(500000);
        o9.setbranchName("Pune");
        o9.setIfscCode("IFSC0010");

        BankAccount o10 = new BankAccount();
        o10.setAccountNumber("ACC100");
        o10.setAccountHolderName("Ajit");
        o10.setaccountType("saving");
        o10.setBalance(500000);
        o10.setbranchName("Pune");
        o10.setIfscCode("IFSC0010");

        o1.displayDetails();
        o2.displayDetails();
        o3.displayDetails();
        o4.displayDetails();
        o5.displayDetails();
        o6.displayDetails();
        o7.displayDetails();
        o8.displayDetails();
        o9.displayDetails();
        o10.displayDetails();

    }




}



