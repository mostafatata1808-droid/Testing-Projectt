import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;


public class WhiteBoxTests {
    private Account account;
    private TransactionProcessor processor;

    @Before
    public void setUp() {
        processor = new TransactionProcessor();
    }


    
    @Test
    public void testWB01_DepositClosedAccountPath() {
        account = new Account("WB001", "Ahmed Tester", 100.0, "Closed");
        boolean result = account.deposit(50.0);
        assertFalse("Deposit to closed account should return false", result);
        assertEquals("Balance unchanged", 100.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB02_DepositNegativeAmountPath() {
        account = new Account("WB002", "Mohamed Tester", 100.0, "Verified");
        boolean result = account.deposit(-10.0);
        assertFalse("Negative deposit should return false", result);
        assertEquals("Balance unchanged", 100.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB03_DepositZeroAmountPath() {
        account = new Account("WB003", "Fatima Tester", 100.0, "Verified");
        boolean result = account.deposit(0.0);
        assertFalse("Zero deposit should return false", result);
    }

    
    @Test
    public void testWB04_DepositSuccessPath() {
        account = new Account("WB004", "Karim Tester", 100.0, "Verified");
        boolean result = account.deposit(50.0);
        assertTrue("Valid deposit should return true", result);
        assertEquals("Balance increased", 150.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB05_DepositSuspendedAccount() {
        account = new Account("WB005", "Aisha Tester", 100.0, "Suspended");
        boolean result = account.deposit(50.0);
        assertTrue("Deposit to suspended account should succeed", result);
        assertEquals("Balance increased", 150.0, account.getBalance(), 0.01);
    }


    
    @Test
    public void testWB06_WithdrawClosedAccountPath() {
        account = new Account("WB006", "Sara Tester", 100.0, "Closed");
        boolean result = account.withdraw(50.0);
        assertFalse("Withdraw from closed account should return false", result);
        assertEquals("Balance unchanged", 100.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB07_WithdrawSuspendedAccountPath() {
        account = new Account("WB007", "Hoda Tester", 100.0, "Suspended");
        boolean result = account.withdraw(50.0);
        assertFalse("Withdraw from suspended account should return false", result);
        assertEquals("Balance unchanged", 100.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB08_WithdrawInsufficientFundsPath() {
        account = new Account("WB008", "Youssef Tester", 100.0, "Verified");
        boolean result = account.withdraw(150.0);
        assertFalse("Withdraw exceeding balance should return false", result);
        assertEquals("Balance unchanged", 100.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB09_WithdrawSuccessPath() {
        account = new Account("WB009", "Nour Tester", 100.0, "Verified");
        boolean result = account.withdraw(50.0);
        assertTrue("Valid withdrawal should return true", result);
        assertEquals("Balance decreased", 50.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testWB10_WithdrawExactBalance() {
        account = new Account("WB010", "Layla Tester", 100.0, "Verified");
        boolean result = account.withdraw(100.0);
        assertTrue("Withdraw exact balance should succeed", result);
        assertEquals("Balance should be zero", 0.0, account.getBalance(), 0.01);
    }


    
    @Test
    public void testWB11_TransferSourceClosed() {
        Account from = new Account("WB011", "Sender Ahmed", 100.0, "Closed");
        Account to = new Account("WB012", "Receiver Sara", 50.0, "Verified");
        boolean result = from.transfer(50.0, to);
        assertFalse("Transfer from closed account should fail", result);
    }

    
    @Test
    public void testWB12_TransferSourceSuspended() {
        Account from = new Account("WB013", "Sender Karim", 100.0, "Suspended");
        Account to = new Account("WB014", "Receiver Hoda", 50.0, "Verified");
        boolean result = from.transfer(50.0, to);
        assertFalse("Transfer from suspended account should fail", result);
    }

    
    @Test
    public void testWB13_TransferInvalidAmount() {
        Account from = new Account("WB015", "Sender Youssef", 100.0, "Verified");
        Account to = new Account("WB016", "Receiver Nour", 50.0, "Verified");
        boolean result = from.transfer(-10.0, to);
        assertFalse("Transfer with negative amount should fail", result);
    }

    
    @Test
    public void testWB14_TransferInsufficientFunds() {
        Account from = new Account("WB017", "Sender Mahmoud", 100.0, "Verified");
        Account to = new Account("WB018", "Receiver Dalia", 50.0, "Verified");
        boolean result = from.transfer(150.0, to);
        assertFalse("Transfer exceeding balance should fail", result);
    }

    
    @Test
    public void testWB15_TransferTargetClosed() {
        Account from = new Account("WB019", "Sender Tamer", 100.0, "Verified");
        Account to = new Account("WB020", "Receiver Mariam", 50.0, "Closed");
        boolean result = from.transfer(50.0, to);
        assertFalse("Transfer to closed account should fail", result);
    }

    
    @Test
    public void testWB16_TransferNullTarget() {
        Account from = new Account("WB021", "Sender Samir", 100.0, "Verified");
        boolean result = from.transfer(50.0, null);
        assertFalse("Transfer to null account should fail", result);
    }

    
    @Test
    public void testWB17_TransferSuccessPath() {
        Account from = new Account("WB022", "Sender Rami", 100.0, "Verified");
        Account to = new Account("WB023", "Receiver Salma", 50.0, "Verified");
        boolean result = from.transfer(30.0, to);
        assertTrue("Valid transfer should succeed", result);
        assertEquals("Source balance decreased", 70.0, from.getBalance(), 0.01);
        assertEquals("Target balance increased", 80.0, to.getBalance(), 0.01);
    }


    
    @Test
    public void testWB18_ValidateAmountValidRange() {
        assertTrue("Amount in valid range should pass", processor.validateAmount(100.0));
        assertTrue("Minimum amount should pass", processor.validateAmount(0.01));
        assertTrue("Maximum amount should pass", processor.validateAmount(100000.0));
    }

    
    @Test
    public void testWB19_ValidateAmountBelowMinimum() {
        assertFalse("Amount below minimum should fail", processor.validateAmount(0.009));
        assertFalse("Zero amount should fail", processor.validateAmount(0.0));
        assertFalse("Negative amount should fail", processor.validateAmount(-10.0));
    }

    
    @Test
    public void testWB20_ValidateAmountAboveMaximum() {
        assertFalse("Amount above maximum should fail", processor.validateAmount(100000.01));
    }
}


