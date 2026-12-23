public class BankAccountTest {
    public static void main(String[] args) {
        expectInvalid(null, 0, 100);
        expectInvalid(" ", 0, 100);
        expectInvalid("1001", -1, 100);
        expectInvalid("1001", 0, 0);

        Customer first = new Customer("First person");
        Customer second = new Customer("Second person");
        BankAccount account = new CheckingAccount(first, "1001", 0);
        check(account.deposit(100_000), "positive deposit");
        check(!account.deposit(0) && !account.deposit(-1), "invalid deposits");
        check(!account.withdraw(first, 0) && !account.withdraw(first, -1), "invalid withdrawals");
        check(!account.withdraw(first, 100_001), "overdraft");
        check(!account.deposit(Long.MAX_VALUE), "deposit overflow");
        check(!account.withdraw(first, Long.MAX_VALUE), "withdrawal overflow");
        check(account.getBalanceInCents() == 100_000, "rejections preserve balance");

        check(!account.closeAccount(), "cannot close with funds");
        check(account.freezeAccount(), "freeze");
        check(!account.deposit(100) && !account.withdraw(first, 100), "frozen account");
        check(account.activateAccount(), "reactivate");
        check(account.withdraw(first, 50_000), "withdraw at fee threshold");
        check(account.getBalanceInCents() == 50_000, "no fee at threshold");
        check(account.withdraw(first, 50_000) && account.closeAccount(), "close empty account");
        check(!account.activateAccount() && !account.freezeAccount(), "permanent closure");
        check(!account.deposit(1) && !account.withdraw(first, 1), "closed account");
        check(account.getAccountStatus().equals("CLOSED"), "status preserved");

        BankAccount savings = new SavingsAccount(second, "1002", 50_200, 50_100);
        check(!savings.withdraw(first, 10_000), "another customer denied");
        check(!savings.withdraw(null, 10_000), "missing requester denied");
        check(!savings.withdraw(new Customer("Second person"), 10_000), "same name denied");
        check(savings.getBalanceInCents() == 50_200, "authorization preserves balance");
        check(!savings.withdraw(second, 50_001), "one cent short of fee");
        check(savings.getBalanceInCents() == 50_200, "fee rejection preserves balance");
        check(savings.deposit(1) && savings.withdraw(second, 50_001), "exact funds including fee");
        check(savings.getBalanceInCents() == 0, "two dollar fee");
        check(savings.deposit(100), "replenish account");
        check(!savings.withdraw(second, 100), "daily limit exceeded by one cent");
        check(savings.withdraw(second, 99), "exact daily limit excluding fee");
        check(savings.getBalanceInCents() == 1, "final balance");
        checkProduct(new CheckingAccount(first, "2001", 100_000), first, 0, 500);
        checkProduct(new SavingsAccount(first, "2002", 100_000), first, 4_000, 200);
        checkProduct(new BusinessAccount(first, "2003", 100_000), first, 2_000, 1_000);
        BankAccount large = new SavingsAccount(first, "2004", Long.MAX_VALUE);
        check(large.calculateInterestInCents() == Long.MAX_VALUE / 25, "large balance interest");
        System.out.println("All BankAccount checks passed.");
    }

    private static void checkProduct(BankAccount account, Customer owner, long interest, long fee) {
        String type = account.getAccountType();
        check(account.calculateInterestInCents() == interest, type + " interest");
        check(account.getBalanceInCents() == 100_000, type + " estimate preserves balance");
        check(account.withdraw(owner, 50_001), type + " withdrawal");
        check(account.getBalanceInCents() == 49_999 - fee, type + " fee");
    }

    private static void expectInvalid(String number, long balance, long limit) {
        try {
            new CheckingAccount(new Customer("First person"), number, balance, limit);
            throw new AssertionError("Invalid account was created");
        } catch (IllegalArgumentException expected) {
            // Constructor rejected the invalid input.
        }
    }

    private static void check(boolean passed, String description) {
        if (!passed) {
            throw new AssertionError(description);
        }
    }
}
