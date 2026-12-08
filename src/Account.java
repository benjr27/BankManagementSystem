public class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
            System.out.println("Available balance is:"+balance);
            System.out.println();
        } else {
            System.out.println("Invalid deposit amoun");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Amount withdrawn");
                System.out.println("Available balance is:"+balance);
                System.out.println();
            } else {
                System.out.println("Balance is insufficient");
            }
        } else {
            System.out.println("Invalid withdrawal amount");
        }
    }

    public void displayAccountDetails(){
        System.out.println("Account number:"+accountNumber);
        System.out.println("Account holder name:"+accountHolderName);
        System.out.println("Current balance:"+balance);
        System.out.println();
    }

    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
}
