public class Main {
    public static void main(String[] args) {
        // Simulate two customers whose identities are already known.
        Customer firstPerson = new Customer("First person");
        Customer secondPerson = new Customer("Second person");

        BankAccount firstPersonAccount =
                new CheckingAccount(firstPerson, "1001", 100000);

        BankAccount secondPersonAccount =
                new SavingsAccount(secondPerson, "1002", 50000);

        displayWelcome();
        displayAccount(firstPerson.getName(), firstPersonAccount.getAccountNumber(),
                firstPersonAccount.getAccountType());
        displayBalance(firstPersonAccount.getBalanceInCents());

        // Deposit $100 into the first person's account.
        boolean deposited = firstPersonAccount.deposit(10000);
        System.out.println(deposited ? "$100 deposit successful" : "$100 deposit rejected");
        displayBalance(firstPersonAccount.getBalanceInCents());

        // Withdraw $200 from the first person's account.
        boolean withdrawn = firstPersonAccount.withdraw(firstPerson, 20000);
        System.out.println(withdrawn ? "$200 withdrawal successful" : "$200 withdrawal rejected");
        displayBalance(firstPersonAccount.getBalanceInCents());

        // A rejected withdrawal leaves the balance unchanged.
        boolean extraWithdrawal = firstPersonAccount.withdraw(firstPerson, 100000);
        System.out.println(extraWithdrawal ? "$1000 withdrawal successful" : "$1000 withdrawal rejected");
        displayBalance(firstPersonAccount.getBalanceInCents());

        System.out.println();
        displayAccount(secondPerson.getName(), secondPersonAccount.getAccountNumber(),
                secondPersonAccount.getAccountType());
        displayBalance(secondPersonAccount.getBalanceInCents());
        boolean allowed = secondPersonAccount.withdraw(firstPerson, 10_000);
        System.out.println("First person withdrawing $100 from account 1002: "
                + (allowed ? "approved" : "denied"));
        displayBalance(secondPersonAccount.getBalanceInCents());
        BankAccount business = new BusinessAccount(firstPerson, "1003", 1_000_000);
        System.out.println("\nEstimated annual interest at current balances");
        BankAccount[] accounts = {firstPersonAccount, secondPersonAccount, business};
        for (BankAccount account : accounts) {
            long interest = account.calculateInterestInCents();
            System.out.printf("%s (%s): $%d.%02d%n", account.getAccountType(),
                    account.getAccountNumber(), interest / 100, interest % 100);
        }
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
