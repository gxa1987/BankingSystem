public class Main {
    public static void main(String[] args) {
        BankAccount firstPersonAccount =
                new BankAccount("1001", "Checking", 100000);

        BankAccount secondPersonAccount =
                new BankAccount("1002", "Savings", 50000);

        displayWelcome();
        displayAccount("First person", firstPersonAccount.getAccountNumber(),
                firstPersonAccount.getAccountType());
        displayBalance(firstPersonAccount.getBalanceInCents());

        // Deposit $100 into the first person's account.
        firstPersonAccount.deposit(10000);
        System.out.println("After depositing $100:");
        displayBalance(firstPersonAccount.getBalanceInCents());

        // Withdraw $200 from the first person's account.
        firstPersonAccount.withdraw(20000);
        System.out.println("After withdrawing $200:");
        displayBalance(firstPersonAccount.getBalanceInCents());

        System.out.println();
        displayAccount("Second person", secondPersonAccount.getAccountNumber(),
                secondPersonAccount.getAccountType());
        displayBalance(secondPersonAccount.getBalanceInCents());
        displayFooter();
    }


     // Method 1: Welcome message
    public static void displayWelcome() {
        System.out.println("======= WELCOME TO BANK =======");
        System.out.println();
    }

    // Method 2: Customer information
    public static void displayAccount(
            String name, String number, String type) {

        System.out.println("Customer Name: " + name);
        System.out.println("Account Number: " + number);
        System.out.println("Account Type: " + type);
    }
    
    // Method 3: Display balance
    public static void displayBalance(long balance) {

        System.out.printf("Available Balance: $%d.%02d%n",
                balance / 100, balance % 100);
    }

    // Method 4: Closing line
    public static void displayFooter() {
        System.out.println();
        System.out.println("===============================");
    }
}
