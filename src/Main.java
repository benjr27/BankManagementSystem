import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Account[] accounts = new Account[10];
        int count = FileHandler.loadAccounts(accounts);
        int choice = 0;

        while (choice != 7) {

            System.out.println("\n================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Balance");
            System.out.println("7. Exit");

            System.out.print("\nPlease select an option (1-7): ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {

                    if (count >= accounts.length) {
                        System.out.println("\nAccount list is full!");
                        break;
                    }

                    System.out.println("\n--- Create New Account ---");

                    System.out.print("Enter account number: ");
                    int accountNumber = sc.nextInt();

                    boolean accountExists = false;

                    for (int i = 0; i < count; i++) {

                        if (accounts[i].getAccountNumber() == accountNumber) {
                            accountExists = true;
                            break;
                        }
                    }

                    if (accountExists) {
                        System.out.println("\nAccount number already exists!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    try {
                        accounts[count] = new Account(accountNumber, name, balance);
                        FileHandler.saveAccount(accounts[count]);
                        count++;

                        System.out.println("\nAccount created successfully!");
                        System.out.println("Welcome, " + name + "!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("\nAccount creation failed: " + e.getMessage());
                    }

                    break;
                }

                case 2:

                    if (count == 0) {
                        System.out.println("\nNo accounts available!");
                    } else {

                        System.out.println("\n--- All Account Details ---");

                        for (int i = 0; i < count; i++) {
                            accounts[i].displayAccountDetails();
                        }

                        System.out.println("Total accounts: " + count);
                    }

                    break;

                case 3:

                    System.out.println("\n--- Search Account ---");

                    System.out.print("Enter account number to search: ");
                    int searchNumber = sc.nextInt();

                    Account searchAccount = findAccount(accounts, count, searchNumber);

                    if (searchAccount != null) {
                        System.out.println("\nAccount found successfully!");
                        searchAccount.displayAccountDetails();
                    } else {
                        System.out.println("\nAccount not found!");
                    }

                    break;

                case 4:

                    System.out.println("\n--- Deposit Money ---");

                    System.out.print("Enter account number: ");
                    int depositNumber = sc.nextInt();

                    Account depositAccount = findAccount(accounts, count, depositNumber);

                    if (depositAccount != null) {

                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();

                        depositAccount.deposit(depositAmount);
                        depositAccount.displayAccountDetails();

                    } else {
                        System.out.println("\nAccount not found!");
                    }

                    break;

                case 5:

                    System.out.println("\n--- Withdraw Money ---");

                    System.out.print("Enter account number: ");
                    int withdrawNumber = sc.nextInt();

                    Account withdrawAccount = findAccount(accounts, count, withdrawNumber);

                    if (withdrawAccount != null) {

                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();

                        withdrawAccount.withdraw(withdrawAmount);
                        withdrawAccount.displayAccountDetails();

                    } else {
                        System.out.println("\nAccount not found!");
                    }

                    break;

                case 6:

                    System.out.println("\n--- Check Balance ---");

                    System.out.print("Enter account number: ");
                    int balanceNumber = sc.nextInt();

                    Account balanceAccount = findAccount(accounts, count, balanceNumber);

                    if (balanceAccount != null) {

                        System.out.println("\nAccount verified successfully!");
                        System.out.println("Account Holder: "
                                + balanceAccount.getAccountHolderName());
                        System.out.println("Available Balance: "
                                + balanceAccount.getBalance());

                    } else {
                        System.out.println("\nAccount not found!");
                    }

                    break;

                case 7:

                    System.out.println("\n================================");
                    System.out.println("Thank you for using our banking system!");
                    System.out.println("Have a nice day!");
                    System.out.println("================================");

                    break;

                default:

                    System.out.println("\nInvalid choice!");
                    System.out.println("Please select a number between 1 and 7.");

                    break;
            }

            // 2-second delay before displaying the next menu
            if (choice != 7) {

                try {
                    Thread.sleep(2000);

                } catch (InterruptedException e) {

                    System.out.println("Delay interrupted!");
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        sc.close();
    }

    // Reusable method to search for an account
    public static Account findAccount(Account[] accounts, int count, int accountNumber) {

        for (int i = 0; i < count; i++) {

            if (accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }

        return null;
    }
}