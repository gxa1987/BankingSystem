public final class CheckingAccount extends BankAccount {
    public CheckingAccount(Customer owner, String accountNumber, long balanceInCents) {
        this(owner, accountNumber, balanceInCents, Long.MAX_VALUE);
    }

    public CheckingAccount(Customer owner, String accountNumber, long balanceInCents,
                           long dailyLimitInCents) {
        super(owner, accountNumber, balanceInCents, dailyLimitInCents);
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    public long calculateInterestInCents() {
        return 0;
    }

    @Override
    protected long calculateWithdrawalFee(long amountInCents) {
        return amountInCents > FEE_THRESHOLD_IN_CENTS ? 500 : 0;
    }
}
