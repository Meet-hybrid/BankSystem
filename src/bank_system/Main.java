package bank_system;

import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);
    private static BankApp myBankApp;
    private static Bank accessBank;
    private static Bank gtBank;

    public static void main(String[] args) {
        accessBank = new Bank("Access Bank", "004");
        gtBank = new Bank("GTBank", "058");
        myBankApp = new BankApp(); // No specific bank, can handle multiple
        displayMainMenu();
    }

    public static void displayMainMenu() {
        String menu = """
                ===============================
                WELCOME TO HYBRID'S BANK SYSTEM
                ===============================
                1. Create Account
                2. Deposit Money
                3. Withdraw Money
                4. Check Balance
                5. Transfer Money
                6. Find Account Details
                7. Exit
                Select an option to continue:""".formatted(myBankApp.getBankName());

        System.out.println(menu);
        String userChoice = input.nextLine();

            switch (userChoice) {
                case "1" -> createAccount();
                case "2" -> deposit();
                case "3" -> withdraw();
                case "4" -> checkBalance();
                case "5" -> transfer();
                case "6" -> findAccount();
                case "7" -> exitApp();
                default -> {
                    System.out.println("Invalid choice, try again.");
                    displayMainMenu();
                }
            }

    }

    private static void createAccount() {
        System.out.println("Choose a bank:");
        System.out.println("1. Access Bank");
        System.out.println("2. GTBank");
        System.out.print("Enter choice: ");
        String bankChoice = input.nextLine();

        Bank selectedBank;
        switch (bankChoice) {
            case "1" -> selectedBank = accessBank;
            case "2" -> selectedBank = gtBank;
            default -> {
                System.out.println("Invalid choice, defaulting to Access Bank.");
                selectedBank = accessBank;
            }
        }

        System.out.print("Enter your full name: ");
        String userName = input.nextLine();

        int accountId = myBankApp.createAccount(userName, selectedBank);
        Account account = myBankApp.findAccountById(accountId);

        System.out.println("\nSUCCESS!");
        System.out.println("Account Name: " + account.getName());
        System.out.println("Bank: " + account.getBank().getName());
        System.out.println("NUBAN: " + account.getNuban());
        System.out.println("BVN: " + account.getBvn());
        System.out.println("Keep your ID safe: " + account.getId());
        displayMainMenu();

    }

//    private static void deposit() {
//        System.out.print("Enter Account ID: ");
//        int id = Integer.parseInt(input.nextLine());
//        Account account = myBankApp.findAccountById(id);
//
//        if (account != null) {
//          System.out.print("Enter Amount to be deposited: ");
//          int amount = Integer.parseInt(input.nextLine());
//          try {
//              account.deposit(amount);
//              System.out.println("Deposited Successfully! New balance: " + account.getBalance());
//          } catch (Exception e) {
//              System.out.println("Error: " + e.getMessage());
//          }
//        }
//          else {
//              System.out.println("Account not found!");
//            }
//          goToMainMenu();
//        }

        private static void deposit() {
        System.out.print("Enter 10-digit NUBAN: ");
        String userNuban = input.nextLine();

        Account account = myBankApp.findAccountByNuban(userNuban);

        if (account != null) {
            System.out.print("Enter Amount to be deposited: ");
            int amount = Integer.parseInt(input.nextLine());
            account.deposit(amount);
            System.out.println("Deposited Successfully! New balance: " + account.getBalance());
        } else {
            System.out.println("Account not found!");
        }
            displayMainMenu();

        }

    private static void transfer() {
        System.out.print("Enter sender's 10-digit NUBAN: ");
        String senderNuban = input.nextLine();

        Account sender = myBankApp.findAccountByNuban(senderNuban);
        if (sender == null) {
            System.out.println("Sender account not found!");
            displayMainMenu();
            return;
        }

        System.out.print("Enter recipient's 10-digit NUBAN: ");
        String recipientNuban = input.nextLine();

        Account recipient = myBankApp.findAccountByNuban(recipientNuban);
        if (recipient == null) {
            System.out.println("Recipient account not found!");
            displayMainMenu();
            return;
        }

        System.out.print("Enter transfer amount: ");
        int amount = Integer.parseInt(input.nextLine());

        try {
            NIBBS.transfer(sender, recipient, amount);
            System.out.println("Transfer successful!");
            if (!sender.getBank().equals(recipient.getBank())) {
                System.out.println("Inter-bank transfer fee applied: 50 Naira");
            }
            System.out.println("New balance for sender: " + sender.getBalance());
        } catch (Exception e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }

        displayMainMenu();
    }

        private static void goToMainMenu() {
            System.out.println("\nPress ENTER to return to main menu...!");
            input.nextLine();
            displayMainMenu();
        }

        private static  void exitApp() {
            System.out.println("Thank you for banking with us. Goodbye!");
            System.exit(0);
        }

        private static void withdraw() {
        System.out.print("Enter Account ID: ");
        int id = Integer.parseInt(input.nextLine());
        Account account = myBankApp.findAccountById(id);

        if (account != null) {
            System.out.print("Enter Amount to be withdrawn: ");
            int amount = Integer.parseInt(input.nextLine());
            try {
                account.withdraw(amount);
                System.out.println("Withdrawn Successfully! New balance: " + account.getBalance());
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        } else {
            System.out.println("Account not found!");
        }
        goToMainMenu();
        }

        private static void checkBalance() {
            System.out.print("Enter Account ID: ");
            int id = Integer.parseInt(input.nextLine());
            Account account = myBankApp.findAccountById(id);

            if (account != null) {
                System.out.println("Current balance: " + account.getName() + ": " + account.getBalance());
            } else {
                System.out.println("Account not found!");
            }
        }

        private static void findAccount() {
        System.out.print("Enter Account ID: ");
            int id = Integer.parseInt(input.nextLine());
            Account account = myBankApp.findAccountById(id);

            if (account != null) {
                System.out.println("\nAccount found");
                System.out.println("Name: " + account.getName());
                System.out.println("Nuban: " + account.getNuban());
                System.out.println("BVN: " + account.getBvn());
            } else {
                System.out.println("Account not found!");
                goToMainMenu();

            }
        }

}
