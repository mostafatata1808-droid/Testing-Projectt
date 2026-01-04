import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;


public class StateBasedTests {
    private AccountService accountService;

    @Before
    public void setUp() {
        accountService = new AccountService();
    }


    
    @Test
    public void testSB01_UnverifiedToVerified() {
        Account account = accountService.createAccount("SB001", "Ahmed Hassan", 100.0);
        assertEquals("Account should start as Unverified", "Unverified", account.getStatus());
        
        boolean result = accountService.verifyAccount("SB001");
        assertTrue("Verify should succeed", result);
        assertEquals("Account should be Verified", "Verified", account.getStatus());
    }

    
    @Test
    public void testSB02_VerifiedToSuspended() {
        Account account = accountService.createAccount("SB002", "Mohamed Ali", 500.0);
        accountService.verifyAccount("SB002");
        assertEquals("Account should be Verified", "Verified", account.getStatus());
        
        boolean result = accountService.suspendAccount("SB002");
        assertTrue("Suspend should succeed", result);
        assertEquals("Account should be Suspended", "Suspended", account.getStatus());
    }

    
    @Test
    public void testSB03_AnyStateToClosed() {
        Account account1 = accountService.createAccount("SB003A", "Omar Farouk", 200.0);
        accountService.verifyAccount("SB003A");
        accountService.closeAccount("SB003A");
        assertEquals("Account should be Closed", "Closed", account1.getStatus());
        
        Account account2 = accountService.createAccount("SB003B", "Fatima Mostafa", 300.0);
        accountService.verifyAccount("SB003B");
        accountService.suspendAccount("SB003B");
        accountService.closeAccount("SB003B");
        assertEquals("Account should be Closed", "Closed", account2.getStatus());
    }

    
    @Test
    public void testSB04_SuspendedToVerified() {
        Account account = accountService.createAccount("SB004", "Karim Naguib", 400.0);
        accountService.verifyAccount("SB004");
        accountService.suspendAccount("SB004");
        assertEquals("Account should be Suspended", "Suspended", account.getStatus());
        
        boolean result = accountService.appealSuspension("SB004");
        assertTrue("Appeal should succeed", result);
        assertEquals("Account should be Verified", "Verified", account.getStatus());
    }

    
    @Test
    public void testSB05_IllegalAppealTransition() {
        Account account = accountService.createAccount("SB005", "Aisha El-Sayed", 500.0);
        accountService.verifyAccount("SB005");
        
        boolean result = accountService.appealSuspension("SB005");
        assertFalse("Appeal from Verified should fail", result);
        assertEquals("Account should remain Verified", "Verified", account.getStatus());
    }


    
    @Test
    public void testSB06_VerifiedStateAllowedActions() {
        Account account = accountService.createAccount("SB006", "Sara Ibrahim", 1000.0);
        accountService.verifyAccount("SB006");
        
        assertTrue("Deposit should work in Verified state", account.deposit(100.0));
        assertEquals("Balance should increase", 1100.0, account.getBalance(), 0.01);
        
        assertTrue("Withdraw should work in Verified state", account.withdraw(50.0));
        assertEquals("Balance should decrease", 1050.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testSB07_SuspendedStateRestrictions() {
        Account account = accountService.createAccount("SB007", "Khaled Mansour", 500.0);
        accountService.verifyAccount("SB007");
        accountService.suspendAccount("SB007");
        
        assertTrue("Deposit should work in Suspended state", account.deposit(100.0));
        
        assertFalse("Withdraw should NOT work in Suspended state", account.withdraw(50.0));
        
        Account target = accountService.createAccount("SB007T", "Target User", 200.0);
        accountService.verifyAccount("SB007T");
        assertFalse("Transfer should NOT work from Suspended state", account.transfer(50.0, target));
    }

    
    @Test
    public void testSB08_ClosedStateRestrictions() {
        Account account = accountService.createAccount("SB008", "Hoda Kamal", 300.0);
        accountService.verifyAccount("SB008");
        accountService.closeAccount("SB008");
        
        assertFalse("Deposit should NOT work in Closed state", account.deposit(100.0));
        assertEquals("Balance should not change", 300.0, account.getBalance(), 0.01);
        
        assertFalse("Withdraw should NOT work in Closed state", account.withdraw(50.0));
        assertEquals("Balance should not change", 300.0, account.getBalance(), 0.01);
        
        Account target = accountService.createAccount("SB008T", "Target User", 200.0);
        accountService.verifyAccount("SB008T");
        assertFalse("Transfer should NOT work from Closed state", account.transfer(50.0, target));
    }

    
    @Test
    public void testSB09_UnverifiedStateBehavior() {
        Account account = accountService.createAccount("SB009", "Youssef Abdelrahman", 200.0);
        
        assertTrue("Deposit should work in Unverified state", account.deposit(100.0));
        
        assertTrue("Withdraw should work in Unverified state", account.withdraw(50.0));
    }


    
    @Test
    public void testSB10_StateTransitionMatrix() {
        Account unverified = accountService.createAccount("SB010U", "Unverified User", 100.0);
        Account verified = accountService.createAccount("SB010V", "Verified User", 200.0);
        accountService.verifyAccount("SB010V");
        Account suspended = accountService.createAccount("SB010S", "Suspended User", 300.0);
        accountService.verifyAccount("SB010S");
        accountService.suspendAccount("SB010S");
        Account closed = accountService.createAccount("SB010C", "Closed User", 400.0);
        accountService.verifyAccount("SB010C");
        accountService.closeAccount("SB010C");
        
        assertTrue("Unverified â†’ Verified", accountService.verifyAccount("SB010U"));
        assertTrue("Verified â†’ Suspended", accountService.suspendAccount("SB010V"));
        assertTrue("Suspended â†’ Verified (Appeal)", accountService.appealSuspension("SB010S"));
        assertTrue("Any â†’ Closed", accountService.closeAccount("SB010V"));
        
        assertFalse("Cannot verify already verified", accountService.verifyAccount("SB010V"));
        assertFalse("Cannot appeal from non-suspended", accountService.appealSuspension("SB010V"));
    }

    
    @Test
    public void testSB11_DepositInClosedState() {
        Account account = accountService.createAccount("SB011", "Nour Abdelaziz", 500.0);
        accountService.verifyAccount("SB011");
        accountService.closeAccount("SB011");
        
        boolean result = account.deposit(100.0);
        assertFalse("Deposit in Closed state should fail", result);
        assertEquals("Balance unchanged", 500.0, account.getBalance(), 0.01);
    }

    
    @Test
    public void testSB12_AppealFromSuspendedToVerified() {
        Account account = accountService.createAccount("SB012", "Layla Saad", 600.0);
        accountService.verifyAccount("SB012");
        accountService.suspendAccount("SB012");
        
        assertFalse("Cannot withdraw while suspended", account.withdraw(50.0));
        
        accountService.appealSuspension("SB012");
        
        assertTrue("Can withdraw after appeal", account.withdraw(50.0));
        assertEquals("Balance decreased", 550.0, account.getBalance(), 0.01);
    }
}


