public class BankAccount {
    private String accountNumber;
    private String accountType;
    private long balanceInCents;

    BankAccount(String accountNumber, String accountType, long balanceInCents) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balanceInCents = balanceInCents;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }

    void deposit(long amountInCents) {
        balanceInCents = balanceInCents + amountInCents;
    }

    public void withdraw(long amountInCents) {
        long feeInCents = calculateWithdrawalFee(amountInCents);
        balanceInCents = balanceInCents - amountInCents - feeInCents;
    }

    private long calculateWithdrawalFee(long amountInCents) {
        // Practice rule: charge $5 for withdrawals above $500.
        if (amountInCents > 50_000) {
            return 500;
        }
        return 0;
    }
}
