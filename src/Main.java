public class Main {
    public static void main(String[] args) {
        // Account a1=new Account(1234, "Benic Jeroshin", 70000);
        // Account a2=new Account(5678, "Bill Jerwin", 100000);
        // Account a3=new Account(91011, "Melvin", 50000);
        // a1.displayAccountDetails();
        // a2.displayAccountDetails();
        // a3.displayAccountDetails();

        // a1.deposit(30000);
        // a1.withdraw(25000);
        // a1.displayAccountDetails();

        Account[] accounts = new Account[3];

        accounts[0] = new Account(1001, "Ben", 70000);
        accounts[1] = new Account(1002, "John", 40000);
        accounts[2] = new Account(1003, "David", 25000);

        // for(Account acc:accounts){
        // acc.displayAccountDetails();
        // }
        // boolean found = false;
        // for (int i = 0; i < accounts.length; i++) {
        //     if (accounts[i].getAccountNumber() == 1002) {
        //         found = true;
        //         accounts[i].deposit(5000);
        //         accounts[i].displayAccountDetails();
        //     }
        // }
        // if (found == false) {
        //     System.out.println("Account not found");
        // }
        boolean find = false;
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].getAccountNumber() == 1001) {
                find= true;
                accounts[i].displayAccountDetails();
                accounts[i].withdraw(10000);
                accounts[i].displayAccountDetails();
            }
        }
        if (!find) {
            System.out.println("Account not found");
        }
        // accounts[2].deposit(5000);
        // accounts[2].displayAccountDetails();
    }
}
