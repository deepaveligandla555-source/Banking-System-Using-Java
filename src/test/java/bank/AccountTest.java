package bank;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AccountTest {
    private final Account savings = new SavingsAccount("1", "Asha", 1000);
    private final Account current = new CurrentAccount("2", "Ravi", 1000);

    @Test
    void depositIncreasesBalance() {
        savings.deposit(500);
        assertEquals(1500, savings.getBalance(), 0.001);
        assertEquals(2, savings.getHistory().size());
    }

    @Test
    void zeroAndNegativeAmountsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> savings.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> savings.withdraw(-10));
    }

    @Test
    void savingsKeepsMinimumBalance() {
        assertThrows(InsufficientFundsException.class, () -> savings.withdraw(501));
        assertEquals(1000, savings.getBalance(), 0.001);
    }

    @Test
    void currentAllowsOverdraftUpToLimit() throws InsufficientFundsException {
        current.withdraw(6000);
        assertEquals(-5000, current.getBalance(), 0.001);
        assertThrows(InsufficientFundsException.class, () -> current.withdraw(1));
    }

    @Test
    void transferMovesMoney() throws InsufficientFundsException {
        savings.transferTo(current, 200);
        assertEquals(800, savings.getBalance(), 0.001);
        assertEquals(1200, current.getBalance(), 0.001);
    }

    @Test
    void failedTransferChangesNothing() {
        assertThrows(InsufficientFundsException.class, () -> savings.transferTo(current, 900));
        assertEquals(1000, savings.getBalance(), 0.001);
        assertEquals(1000, current.getBalance(), 0.001);
    }
}
