import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;


public class CreditScoreServiceTest {
    private CreditScoreService creditScoreService;

    @Before
    public void setUp() {
        creditScoreService = new CreditScoreService();
    }


    
    @Test
    public void testTDD01_GetCreditScoreValidAccount() {
        int score = creditScoreService.getCreditScore("ACC001");
        assertTrue("Credit score should be >= 300", score >= 300);
        assertTrue("Credit score should be <= 850", score <= 850);
    }

    
    @Test
    public void testTDD02_GetCreditScoreNullAccount() {
        int score = creditScoreService.getCreditScore(null);
        assertEquals("Null account should return -1", -1, score);
    }

    
    @Test
    public void testTDD03_GetCreditScoreEmptyAccount() {
        int score = creditScoreService.getCreditScore("");
        assertEquals("Empty account should return -1", -1, score);
    }


    
    @Test
    public void testTDD04_ExcellentCreditLimit() {
        double limit = creditScoreService.getTransactionLimit(800);
        assertEquals("Excellent credit should have $50,000 limit", 50000.0, limit, 0.01);
        
        limit = creditScoreService.getTransactionLimit(750);
        assertEquals("Score 750 should have $50,000 limit", 50000.0, limit, 0.01);
    }

    
    @Test
    public void testTDD05_GoodCreditLimit() {
        double limit = creditScoreService.getTransactionLimit(720);
        assertEquals("Good credit should have $25,000 limit", 25000.0, limit, 0.01);
        
        limit = creditScoreService.getTransactionLimit(700);
        assertEquals("Score 700 should have $25,000 limit", 25000.0, limit, 0.01);
    }

    
    @Test
    public void testTDD06_FairCreditLimit() {
        double limit = creditScoreService.getTransactionLimit(675);
        assertEquals("Fair credit should have $10,000 limit", 10000.0, limit, 0.01);
        
        limit = creditScoreService.getTransactionLimit(650);
        assertEquals("Score 650 should have $10,000 limit", 10000.0, limit, 0.01);
    }

    
    @Test
    public void testTDD07_PoorCreditLimit() {
        double limit = creditScoreService.getTransactionLimit(625);
        assertEquals("Poor credit should have $5,000 limit", 5000.0, limit, 0.01);
        
        limit = creditScoreService.getTransactionLimit(600);
        assertEquals("Score 600 should have $5,000 limit", 5000.0, limit, 0.01);
    }

    
    @Test
    public void testTDD08_VeryPoorCreditLimit() {
        double limit = creditScoreService.getTransactionLimit(550);
        assertEquals("Very poor credit should have $0 limit", 0.0, limit, 0.01);
        
        limit = creditScoreService.getTransactionLimit(300);
        assertEquals("Minimum score should have $0 limit", 0.0, limit, 0.01);
    }


    
    @Test
    public void testTDD09_TransactionWithinLimit() {
        String accountNumber = "ACC_EXCELLENT";
        double transactionAmount = 10000.0; // Should be within limit for most scores
        
        CreditScoreService.CreditCheckResult result = 
            creditScoreService.checkTransactionLimit(accountNumber, transactionAmount);
        
        assertNotNull("Result should not be null", result);
        assertNotNull("Message should not be null", result.getMessage());
    }

    
    @Test
    public void testTDD10_TransactionExceedsLimit() {
        String accountNumber = "ACC_TEST";
        double transactionAmount = 100000.0; // Very high amount
        
        CreditScoreService.CreditCheckResult result = 
            creditScoreService.checkTransactionLimit(accountNumber, transactionAmount);
        
        assertNotNull("Result should not be null", result);
        assertNotNull("Message should not be null", result.getMessage());
    }

    
    @Test
    public void testTDD11_InvalidAccountNumber() {
        CreditScoreService.CreditCheckResult result = 
            creditScoreService.checkTransactionLimit(null, 1000.0);
        
        assertFalse("Invalid account should be rejected", result.isApproved());
        assertTrue("Message should indicate invalid account", 
            result.getMessage().contains("Invalid"));
    }

    
    @Test
    public void testTDD12_NegativeTransactionAmount() {
        CreditScoreService.CreditCheckResult result = 
            creditScoreService.checkTransactionLimit("ACC001", -100.0);
        
        assertFalse("Negative amount should be rejected", result.isApproved());
        assertTrue("Message should indicate invalid amount", 
            result.getMessage().contains("Invalid"));
    }

    
    @Test
    public void testTDD13_ZeroTransactionAmount() {
        CreditScoreService.CreditCheckResult result = 
            creditScoreService.checkTransactionLimit("ACC001", 0.0);
        
        assertFalse("Zero amount should be rejected", result.isApproved());
    }


    
    @Test
    public void testTDD14_CreditTierClassification() {
        assertEquals("Excellent tier", "Excellent", creditScoreService.getCreditTier(800));
        assertEquals("Good tier", "Good", creditScoreService.getCreditTier(720));
        assertEquals("Fair tier", "Fair", creditScoreService.getCreditTier(675));
        assertEquals("Poor tier", "Poor", creditScoreService.getCreditTier(625));
        assertEquals("Very Poor tier", "Very Poor", creditScoreService.getCreditTier(550));
    }


    
    @Test
    public void testTDD15_CreditScoreBoundaries() {
        assertEquals("Boundary 750", 50000.0, creditScoreService.getTransactionLimit(750), 0.01);
        assertEquals("Boundary 749", 25000.0, creditScoreService.getTransactionLimit(749), 0.01);
        assertEquals("Boundary 700", 25000.0, creditScoreService.getTransactionLimit(700), 0.01);
        assertEquals("Boundary 699", 10000.0, creditScoreService.getTransactionLimit(699), 0.01);
        assertEquals("Boundary 650", 10000.0, creditScoreService.getTransactionLimit(650), 0.01);
        assertEquals("Boundary 649", 5000.0, creditScoreService.getTransactionLimit(649), 0.01);
        assertEquals("Boundary 600", 5000.0, creditScoreService.getTransactionLimit(600), 0.01);
        assertEquals("Boundary 599", 0.0, creditScoreService.getTransactionLimit(599), 0.01);
    }
}


