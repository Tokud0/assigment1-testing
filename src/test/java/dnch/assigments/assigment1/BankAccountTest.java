package dnch.assigments.assigment1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    public void setUp() {
        account = new BankAccount("123", "John Doe", 100.0);
    }

    @Test
    public void testConstructorValidBalance() {
        assertEquals(100.0, account.getBalance(), "Initial balance should be set correctly");
    }

    @Test
    public void testConstructorInvalidBalance() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("123", "John Doe", -50.0),
                "Should throw exception for negative initial balance");
    }

    @Test
    public void testDepositValidAmount() {
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance(), "Balance should increase after deposit");
    }

    @Test
    public void testDepositInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10.0),
                "Should throw exception for negative deposit amount");
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0),
                "Should throw exception for zero deposit amount");
    }

    @Test
    public void testWithdrawValidAmount() {
        account.withdraw(50.0);
        assertEquals(50.0, account.getBalance(), "Balance should decrease after withdrawal");
    }

    @Test
    public void testWithdrawInsufficientFunds() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(150.0),
                "Should throw exception for withdrawal exceeding balance");
    }

    @Test
    public void testWithdrawInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-10.0),
                "Should throw exception for negative withdrawal amount");
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0),
                "Should throw exception for zero withdrawal amount");
    }
}