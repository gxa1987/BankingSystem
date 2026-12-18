public class BankAccountTest {
    public static void main(String[] args) {
        expectInvalid(null, "Checking", 0, 100);
        expectInvalid("1001", " ", 0, 100);
        expectInvalid("1001", "Checking", -1, 100);
        expectInvalid("1001", "Checking", 0, 0);

        Customer first = new Customer("First person");
        Customer second = new Customer("Second person");
        BankAccount account = new BankAccount(first, "1001", "Checking", 0);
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

        BankAccount savings = new BankAccount(second, "1002", "Savings", 50_500, 50_100);
        check(!savings.withdraw(first, 10_000), "another customer denied");
        check(!savings.withdraw(null, 10_000), "missing requester denied");
        check(!savings.withdraw(new Customer("Second person"), 10_000), "same name denied");
        check(savings.getBalanceInCents() == 50_500, "authorization preserves balance");
        check(!savings.withdraw(second, 50_001), "one cent short of fee");
        check(savings.getBalanceInCents() == 50_500, "fee rejection preserves balance");
        check(savings.deposit(1) && savings.withdraw(second, 50_001), "exact funds including fee");
        check(savings.getBalanceInCents() == 0, "five dollar fee");
        check(savings.deposit(100), "replenish account");
        check(!savings.withdraw(second, 100), "daily limit exceeded by one cent");
        check(savings.withdraw(second, 99), "exact daily limit excluding fee");
        check(savings.getBalanceInCents() == 1, "final balance");
        System.out.println("All BankAccount checks passed.");
    }

    private static void expectInvalid(String number, String type, long balance, long limit) {
        try {
            new BankAccount(new Customer("First person"), number, type, balance, limit);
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
