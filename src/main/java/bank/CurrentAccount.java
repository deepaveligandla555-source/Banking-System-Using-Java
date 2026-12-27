package bank;

public class CurrentAccount extends Account {
    public static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(String number, String holder, double openingBalance) {
        super(number, holder, openingBalance);
    }

    @Override
    protected double lowestAllowedBalance() { return -OVERDRAFT_LIMIT; }
}
