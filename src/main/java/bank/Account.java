package bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, double openingBalance) {
        validate(openingBalance);
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        record("OPEN", openingBalance, openingBalance);
    }

    /** The lowest balance this type of account may reach. */
    protected abstract double lowestAllowedBalance();

    public void deposit(double amount) {
        validate(amount);
        record("DEPOSIT", amount, balance + amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        debit("WITHDRAW", amount);
    }

    public void transferTo(Account target, double amount) throws InsufficientFundsException {
        if (target == null || target == this) {
            throw new IllegalArgumentException("Choose a different, existing account");
        }
        debit("TRANSFER OUT", amount); // if this fails, neither balance changes
        target.record("TRANSFER IN", amount, target.balance + amount);
    }

    private void debit(String type, double amount) throws InsufficientFundsException {
        validate(amount);
        if (balance - amount < lowestAllowedBalance()) {
            throw new InsufficientFundsException("Not allowed. You can use up to "
                    + String.format("%.2f", balance - lowestAllowedBalance()));
        }
        record(type, amount, balance - amount);
    }

    private void record(String type, double amount, double newBalance) {
        balance = newBalance;
        history.add(new Transaction(type, amount, balance));
    }

    protected static void validate(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return Collections.unmodifiableList(history); }
}
