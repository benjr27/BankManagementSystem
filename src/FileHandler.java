import java.io.File;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileHandler {

    private static final String FILE_NAME = "accounts.txt";

    // Save account details
    public static void saveAccount(Account account) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME, true))) {

            writer.write(account.getAccountNumber() + ",");
            writer.write(account.getAccountHolderName() + ",");
            writer.write(account.getBalance() + "");
            writer.newLine();

            System.out.println("Account details saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }

    // Load account details
    public static int loadAccounts(Account[] accounts) {

        int count = 0;

        System.out.println(new File(FILE_NAME).getAbsolutePath());
        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null
                    && count < accounts.length) {

                String[] data = line.split(",");

                int accountNumber = Integer.parseInt(data[0]);
                String name = data[1];
                double balance = Double.parseDouble(data[2]);

                accounts[count] = new Account(accountNumber, name, balance);

                count++;
            }

            System.out.println("Account details loaded successfully!");

        } catch (IOException e) {

            System.out.println("No previous account data found or file error.");

        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid account data in file: " + e.getMessage());
        }

        return count;
    }

    public static void updateAccounts(Account[] account, int count) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME, false))) {
            for (int i = 0; i < count; i++) {
                writer.write(account[i].getAccountNumber() + ",");
                writer.write(account[i].getAccountHolderName() + ",");
                writer.write(account[i].getBalance() + "");
                writer.newLine();
            }
            System.out.println("Account updated successfully");

        } catch (IOException e) {
            System.out.println("Error updating accounts: " + e.getMessage());
        }
    }

}