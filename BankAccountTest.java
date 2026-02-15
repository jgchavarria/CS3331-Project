import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
class BankAccountTest {
    private SavingsAccount savings;
    private CheckingAccount checking;
 
    @BeforeEach
    void setUp() {
        savings = new SavingsAccount(500);
        checking = new CheckingAccount(1000);
    }
 
    @Test
    void testDepositSavings() {
        savings.deposit(200);
        assertEquals(700, savings.getBalance(), "Savings balance should be 700 after deposit");
    }
 
    @Test
    void testWithdrawSavings() {
        savings.withdraw(100);
        assertEquals(400, savings.getBalance(), "Savings balance should be 400 after withdrawal");
    }
 
    @Test
    void testWithdrawSavingsInsufficientFunds() {
        savings.withdraw(600);
        assertEquals(500, savings.getBalance(), "Savings balance should remain 500 when insufficient funds");
    }
 
    @Test
    void testDepositChecking() {
        checking.deposit(500);
        assertEquals(1500, checking.getBalance(), "Checking balance should be 1500 after deposit");
    }
 
    @Test
    void testWithdrawChecking() {
        checking.withdraw(200);
        assertEquals(800, checking.getBalance(), "Checking balance should be 800 after withdrawal");
    }
 
 
    //This will fail
    @Test
    void testWithdrawCheckingInsufficientFunds() {
        checking.withdraw(1200);
        assertEquals(1000, checking.getBalance(), "Checking balance should remain 1000 when insufficient funds");
    }
}
 
 
// Most commonly used JUnit assertions
/*
 
Checks if two values are equal.
assertEquals(10, myObject.getBalance());  
 
/Checks if two values are not equal.
assertNotEquals(0, myObject.getBalance());  
 
Checks if a condition is true.
assertTrue(myObject.isActive());  
 
Checks if a condition is false.
assertFalse(myObject.isLocked());  
 
Checks if an object is null.
assertNull(myObject.getUserName());  
 
Checks if an object is not null.
assertNotNull(myObject.getId());  
 
Checks if a method throws an exception.
assertThrows();
 
*/
