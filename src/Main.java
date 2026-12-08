import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Account[] accounts = new Account[10];
        int count = 0;
        int choice = 0;

        while (choice != 7) {

            // Menu display
            System.out.println("\n================================");
            System.out.println("     BANK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Balance");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            // Menu operations
            switch (choice) {

                case 1:
                    // YOUR TASK: Implement Account Creation
                    if (count < accounts.length) {
                        sc.nextLine();
                        System.out.print("Enter the name:");
                        String name = sc.nextLine();
                        System.out.print("Enter acc number:");
                        int acc_no = sc.nextInt();
                        System.out.print("Enter the amount:");
                        double amount = sc.nextDouble();
                        accounts[count] = new Account(acc_no, name, amount);
                        count++;
                        System.out.println("Account created successfully");
                    } else {
                        System.out.println("Account list is full!");
                    }
                    break;

                case 2:
                    System.out.println("Display All Accounts");
                    if (count == 0) {
                        System.out.println("No account existed");
                    } else {
                        for (int i = 0; i < count; i++) {
                            accounts[i].displayAccountDetails();
                        }
                    }
                    break;

                case 3:
                    boolean found = false;
                    System.out.print("Enter the account number:");
                    int num = sc.nextInt();
                    for (int i = 0; i < count; i++) {
                        if (accounts[i].getAccountNumber() == num) {
                            found = true;
                            accounts[i].displayAccountDetails();
                        }
                    }
                    if (!found) {
                        System.out.println("Account not found");
                    }
                    break;

                case 4:
                    boolean dept_found=false;
                    System.out.print("Enter the account number:");
                    int dep_num = sc.nextInt();
                    for (int i = 0; i < count; i++) {
                        if (accounts[i].getAccountNumber() == dep_num) {
                            dept_found=true;
                            System.out.print("Enter the amount to add:");
                            double dept_amount=sc.nextDouble();
                            accounts[i].deposit(dept_amount);
                        }
                    }
                    if(!dept_found) {
                            System.out.println("Account not found");
                        }
                    break;

                case 5:
                    System.out.println("Withdraw Money");
                    break;

                case 6:
                    System.out.println("Check Balance");
                    break;

                case 7:
                    System.out.println("Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }

        sc.close();
    }
}