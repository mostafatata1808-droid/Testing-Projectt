
public class CreditScoreService {
    private static final int EXCELLENT_MIN = 750;
    private static final int GOOD_MIN = 700;
    private static final int FAIR_MIN = 650;
    private static final int POOR_MIN = 600;
    
    private static final double EXCELLENT_LIMIT = 50000.0;
    private static final double GOOD_LIMIT = 25000.0;
    private static final double FAIR_LIMIT = 10000.0;
    private static final double POOR_LIMIT = 5000.0;
    
    
    public int getCreditScore(String accountNumber) {
        if (accountNumber == null || accountNumber.isEmpty()) {
            return -1; // Invalid
        }
        
        int hash = accountNumber.hashCode();
        return 300 + Math.abs(hash % 551); // Range: 300-850
    }
    
    
    public CreditCheckResult checkTransactionLimit(String accountNumber, double transactionAmount) {
        if (accountNumber == null || accountNumber.isEmpty()) {
            return new CreditCheckResult(false, "Invalid account number");
        }
        
        if (transactionAmount <= 0) {
            return new CreditCheckResult(false, "Invalid transaction amount");
        }
        
        int creditScore = getCreditScore(accountNumber);
        
        if (creditScore < 0) {
            return new CreditCheckResult(false, "Unable to retrieve credit score");
        }
        
        double limit = getTransactionLimit(creditScore);
        
        if (transactionAmount > limit) {
            return new CreditCheckResult(false, 
                String.format("Transaction amount $%.2f exceeds credit limit $%.2f for credit score %d", 
                    transactionAmount, limit, creditScore));
        }
        
        return new CreditCheckResult(true, 
            String.format("Transaction approved. Credit score: %d, Limit: $%.2f", creditScore, limit));
    }
    
    
    public double getTransactionLimit(int creditScore) {
        if (creditScore >= EXCELLENT_MIN) {
            return EXCELLENT_LIMIT;
        } else if (creditScore >= GOOD_MIN) {
            return GOOD_LIMIT;
        } else if (creditScore >= FAIR_MIN) {
            return FAIR_LIMIT;
        } else if (creditScore >= POOR_MIN) {
            return POOR_LIMIT;
        } else {
            return 0.0; // Very poor credit - no transactions allowed
        }
    }
    
    
    public String getCreditTier(int creditScore) {
        if (creditScore >= EXCELLENT_MIN) {
            return "Excellent";
        } else if (creditScore >= GOOD_MIN) {
            return "Good";
        } else if (creditScore >= FAIR_MIN) {
            return "Fair";
        } else if (creditScore >= POOR_MIN) {
            return "Poor";
        } else {
            return "Very Poor";
        }
    }
    
    
    public static class CreditCheckResult {
        private boolean approved;
        private String message;
        
        public CreditCheckResult(boolean approved, String message) {
            this.approved = approved;
            this.message = message;
        }
        
        public boolean isApproved() {
            return approved;
        }
        
        public String getMessage() {
            return message;
        }
    }
}


