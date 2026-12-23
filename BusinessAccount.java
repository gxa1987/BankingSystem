public final class BusinessAccount extends BankAccount {
    public BusinessAccount(Customer owner, String accountNumber, long balanceInCents) {
        this(owner, accountNumber, balanceInCents, Long.MAX_VALUE);
    }

    public BusinessAccount(Customer owner, String accountNumber, long balanceInCents,
                           long dailyLimitInCents) {
        super(owner, accountNumber, balanceInCents, dailyLimitInCents);
    }

    @Override
    public String getAccountType() {
        return "Business";
    }

    @Override
    public long calculateInterestInCents() {
        return annualInterestAtPercent(2);
    }

    @Override
    protected long calculateWithdrawalFee(long amountInCents) {
        return amountInCents > FEE_THRESHOLD_IN_CENTS ? 1000 : 0;
    }
}
