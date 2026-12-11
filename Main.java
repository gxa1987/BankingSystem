public class Main {
    public static void main(String[] args) {
        //1. Customer information:
        String customerName = "Govinda";
        String accountNumber = "1001";
        long balanceInCents = 100000;

        // 2. Display welcome message
    displayWelcome();

    // 3. Display account information
    displayAccount(customerName, accountNumber, accountType);

    // 4. Display initial balance
    displayBalance(balanceInCents);

    // 5. Deposit $100
    balanceInCents = deposit(balanceInCents, 10000);

    // 6. Withdraw $200
    balanceInCents = withdraw(balanceInCents, 20000);

    // 7. Display updated balance
    displayBalance(balanceInCents);

    // 8. Display closing message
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
    public static long deposit(long balance, long amount) {
    return balance + amount;
}

public static long withdraw(long balance, long amount) {
    return balance - amount;
}

    // Method 4: Closing line
    public static void displayFooter() {
        System.out.println();
        System.out.println("===============================");
    }
}
