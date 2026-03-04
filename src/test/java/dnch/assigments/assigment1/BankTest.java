package dnch.assigments.assigment1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankTest {

    private Bank bank;
    private BankAccount account1;
    private BankAccount account2;

    @BeforeEach
    public void setUp() {
        bank = new Bank();
        account1 = new BankAccount("1", "John Doe", 100.0);
        account2 = new BankAccount("2", "Jane Smith", 50.0);
        bank.addAccount(account1);
        bank.addAccount(account2);
    }

    @Test
    public void testAddAccount() {
        assertEquals(2, bank.getAccounts().size(), "Bank should have two accounts");
    }

    @Test
    public void testTotalAssets() {
        assertEquals(150.0, bank.getTotalAssets(), "Total assets should be the sum of all account balances");
    }

    @Test
    public void testTransferValidAmount() {
        bank.transfer(account1, account2, 50.0);
        assertEquals(50.0, account1.getBalance(), "Balance of account1 should be reduced");
        assertEquals(100.0, account2.getBalance(), "Balance of account2 should be increased");
    }

    @Test
    public void testTransferInsufficientFunds() {
        assertThrows(IllegalArgumentException.class, () -> bank.transfer(account1, account2, 200.0),
                "Should throw exception when transfer amount exceeds balance");
    }

    @Test
    public void testTransferInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> bank.transfer(account1, account2, -10.0),
                "Should throw exception for negative transfer amount");
    }

    @Test
    public void testTransferNoChangeOnFailure() {
        try {
            bank.transfer(account1, account2, 200.0);
        } catch (IllegalArgumentException e) {
        }
        assertEquals(100.0, account1.getBalance(), "Account1 balance should remain unchanged");
        assertEquals(50.0, account2.getBalance(), "Account2 balance should remain unchanged");
    }
}