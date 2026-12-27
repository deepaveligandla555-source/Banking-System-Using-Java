package bank;

public class SavingsAccount extends Account {
    public static final double MINIMUM_BALANCE = 500;
    public static final double INTEREST_RATE = 0.04;

    public SavingsAccount(String number, String holder, double openingBalance) {
        super(number, holder, openingBalance);
        if (openingBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException("Savings account needs at least " + MINIMUM_BALANCE);
        }
    }

    @Override
    protected double lowestAllowedBalance() { return MINIMUM_BALANCE; }

    /** Adds one year of interest. */
    public void addInterest() {
        deposit(getBalance() * INTEREST_RATE);
    }
}
