import java.time.LocalDate;

public abstract class BankAccount {
    protected static final long FEE_THRESHOLD_IN_CENTS = 50_000;
    private final Customer owner;
    private final String accountNumber;

    private long balanceInCents;
    private String accountStatus = "ACTIVE";
    private final long dailyLimitInCents;
    private LocalDate lastWithdrawalDate;
    private long withdrawnTodayInCents;

    protected BankAccount(Customer owner, String accountNumber, long balanceInCents,
                          long dailyLimitInCents) {
        if (owner == null) {
            throw new IllegalArgumentException("Account owner is required.");
        }
        this.owner = owner;
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required.");
        }
        if (balanceInCents < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        if (dailyLimitInCents <= 0) {
            throw new IllegalArgumentException("Daily withdrawal limit must be positive.");
        }
        this.accountNumber = accountNumber;

        this.balanceInCents = balanceInCents;
        this.dailyLimitInCents = dailyLimitInCents;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public abstract String getAccountType();

    public long getBalanceInCents() {
        return balanceInCents;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public boolean freezeAccount() {
        if (!accountStatus.equals("ACTIVE")) {
            return false;
        }
        accountStatus = "FROZEN";
        return true;
    }

    public boolean activateAccount() {
        if (!accountStatus.equals("FROZEN")) {
            return false;
        }
        accountStatus = "ACTIVE";
        return true;
    }

    public boolean closeAccount() {
        if (accountStatus.equals("CLOSED") || balanceInCents != 0) {
            return false;
        }
        accountStatus = "CLOSED";
        return true;
    }

    public boolean deposit(long amountInCents) {
        if (amountInCents <= 0 || !accountStatus.equals("ACTIVE")) {
            return false;
        }
        // Reject amounts that would overflow a long.
        if (amountInCents > Long.MAX_VALUE - balanceInCents) {
            return false;
        }
        balanceInCents += amountInCents;
        return true;
    }

    public final boolean withdraw(Customer requester, long amountInCents) {
        // Compare customer objects. Two people can have the same name.
        if (requester != owner) {
            return false;
        }
        if (amountInCents <= 0 || !accountStatus.equals("ACTIVE")) {
            return false;
        }
        long feeInCents = calculateWithdrawalFee(amountInCents);
        if (feeInCents < 0 || amountInCents > balanceInCents - feeInCents) {
            return false;
        }

        // Only cash withdrawn counts toward the daily limit.
        LocalDate today = LocalDate.now();
        long alreadyWithdrawn = today.equals(lastWithdrawalDate) ? withdrawnTodayInCents : 0;
        if (amountInCents > dailyLimitInCents - alreadyWithdrawn) {
            return false;
        }

        balanceInCents -= amountInCents + feeInCents;
        lastWithdrawalDate = today;
        withdrawnTodayInCents = alreadyWithdrawn + amountInCents;
        return true;
    }

    protected abstract long calculateWithdrawalFee(long amountInCents);

    // Estimate one year of simple interest without changing the balance.
    public abstract long calculateInterestInCents();

    protected final long annualInterestAtPercent(int percent) {
        // Split before multiplying to avoid overflow. Discard fractional cents.
        return (balanceInCents / 100) * percent + (balanceInCents % 100) * percent / 100;
    }
}
