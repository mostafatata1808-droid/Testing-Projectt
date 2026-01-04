import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;


public class BlackBoxTests {
    private Account account;
    private AccountService accountService;
    private TransactionProcessor transactionProcessor;

    @Before
    public void setUp() {
        accountService = new AccountService();
        transactionProcessor = new TransactionProcessor();
    }


    
    @Test
    public void testBB01_NegativeDeposit() {
        account = new Account("ACC001", "Ahmed Hassan", 1000.0, "Verified");
        boolean result = account.deposit(-100);
        assertFalse("Negative deposit should fail", result);
        assertEquals("Balance should not change", 1000.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB02_ValidDeposit() {
        account = new Account("ACC002", "Mohamed Ali", 500.0, "Verified");
        boolean result = account.deposit(100);
        assertTrue("Valid deposit should succeed", result);
        assertEquals("Balance should increase", 600.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB03_DepositToClosedAccount() {
        account = new Account("ACC003", "Omar Farouk", 200.0, "Closed");
        boolean result = account.deposit(50);
        assertFalse("Deposit to closed account should fail", result);
        assertEquals("Balance should not change", 200.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB04_ValidWithdrawal() {
        account = new Account("ACC004", "Fatima Mostafa", 1000.0, "Verified");
        boolean result = account.withdraw(50);
        assertTrue("Valid withdrawal should succeed", result);
        assertEquals("Balance should decrease", 950.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB05_OverdraftWithdrawal() {
        account = new Account("ACC005", "Karim Naguib", 100.0, "Verified");
        boolean result = account.withdraw(500);
        assertFalse("Overdraft withdrawal should fail", result);
        assertEquals("Balance should not change", 100.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB06_WithdrawalFromSuspendedAccount() {
        account = new Account("ACC006", "Aisha El-Sayed", 500.0, "Suspended");
        boolean result = account.withdraw(50);
        assertFalse("Withdrawal from suspended account should fail", result);
        assertEquals("Balance should not change", 500.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB07_ZeroDeposit() {
        account = new Account("ACC007", "Sara Ibrahim", 300.0, "Verified");
        boolean result = account.deposit(0);
        assertFalse("Zero deposit should fail", result);
    }

    
    @Test
    public void testBB08_VerySmallDeposit() {
        account = new Account("ACC008", "Khaled Mansour", 100.0, "Verified");
        boolean result = account.deposit(0.01);
        assertTrue("Very small deposit should succeed", result);
    }


    
    @Test
    public void testBB09_MinimumValidDeposit() {
        account = new Account("ACC009", "Hoda Kamal", 200.0, "Verified");
        boolean result = account.deposit(0.01);
        assertTrue("Minimum valid deposit should succeed", result);
    }

    
    @Test
    public void testBB10_JustBelowMinimumDeposit() {
        account = new Account("ACC010", "Youssef Abdelrahman", 150.0, "Verified");
        boolean result = account.deposit(0.009);
        assertTrue("Very small deposit is allowed by Account class", result);
        assertEquals("Balance should increase", 150.009, account.getBalance(), 0.001);
    }

    
    @Test
    public void testBB11_WithdrawalEqualToBalance() {
        account = new Account("ACC011", "Nour Abdelaziz", 100.0, "Verified");
        boolean result = account.withdraw(100.0);
        assertTrue("Withdrawal equal to balance should succeed", result);
        assertEquals("Balance should be zero", 0.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testBB12_WithdrawalJustAboveBalance() {
        account = new Account("ACC012", "Layla Saad", 100.0, "Verified");
        boolean result = account.withdraw(100.01);
        assertFalse("Withdrawal above balance should fail", result);
    }


    
    @Test
    public void testBB13_ValidTransfer() {
        Account fromAccount = new Account("ACC013", "Mariam Hassan", 1000.0, "Verified");
        Account toAccount = new Account("ACC014", "Mahmoud Tarek", 500.0, "Verified");
        boolean result = fromAccount.transfer(200.0, toAccount);
        assertTrue("Valid transfer should succeed", result);
        assertEquals("Source balance should decrease", 800.0, fromAccount.getBalance(), 0.01);
        assertEquals("Target balance should increase", 700.0, toAccount.getBalance(), 0.01);
    }

    
    @Test
    public void testBB14_TransferFromSuspended() {
        Account fromAccount = new Account("ACC015", "Salma Hosny", 1000.0, "Suspended");
        Account toAccount = new Account("ACC016", "Yassin Adel", 500.0, "Verified");
        boolean result = fromAccount.transfer(200.0, toAccount);
        assertFalse("Transfer from suspended account should fail", result);
    }

    
    @Test
    public void testBB15_TransferToClosedAccount() {
        Account fromAccount = new Account("ACC017", "Dalia Mostafa", 1000.0, "Verified");
        Account toAccount = new Account("ACC018", "Tamer Fathy", 500.0, "Closed");
        boolean result = fromAccount.transfer(200.0, toAccount);
        assertFalse("Transfer to closed account should fail", result);
    }
}


