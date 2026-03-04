package dnch.assigments.assigment1;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            "50.0, 150.0",
            "100.0, 200.0",
            "250.75, 350.75"
    })
    public void testDeposit(double depositAmount, double expectedBalance) {
        BankAccount account = new BankAccount("123", "John Doe", 100.0);
        account.deposit(depositAmount);
        assertEquals(expectedBalance, account.getBalance(), "Balance should be updated after deposit");
    }

    @ParameterizedTest
    @CsvSource({
            "50.0, 150.0",
            "100.0, 100.0",
            "200.0, 0.0"
    })
    public void testWithdraw(double withdrawAmount, double expectedBalance) {
        BankAccount account = new BankAccount("123", "John Doe", 200.0);
        account.withdraw(withdrawAmount);
        assertEquals(expectedBalance, account.getBalance(), "Balance should be updated after withdrawal");
    }

    @ParameterizedTest
    @CsvSource({
            "250.0",
            "300.0"
    })
    public void testWithdrawInsufficientFunds(double withdrawAmount) {
        BankAccount account = new BankAccount("123", "John Doe", 200.0);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(withdrawAmount),
                "Withdrawal should fail for insufficient funds");
    }
}