public final class SavingsAccount extends BankAccount {
    public SavingsAccount(Customer owner, String accountNumber, long balanceInCents) {
        this(owner, accountNumber, balanceInCents, Long.MAX_VALUE);
    }

    public SavingsAccount(Customer owner, String accountNumber, long balanceInCents,
                           long dailyLimitInCents) {
        super(owner, accountNumber, balanceInCents, dailyLimitInCents);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public long calculateInterestInCents() {
        return annualInterestAtPercent(4);
    }

    @Override
    protected long calculateWithdrawalFee(long amountInCents) {
        return amountInCents > FEE_THRESHOLD_IN_CENTS ? 200 : 0;
    }
}
