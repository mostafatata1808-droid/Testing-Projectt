
public class TransactionProcessor {
    private static final double MAX_TRANSACTION_AMOUNT = 100000.0;
    private static final double MIN_TRANSACTION_AMOUNT = 0.01;

    
    public boolean validateAmount(double amount) {
        return amount >= MIN_TRANSACTION_AMOUNT && amount <= MAX_TRANSACTION_AMOUNT;
    }

    
    public TransactionResult processDeposit(Account account, double amount) {
        if (account == null) {
            return new TransactionResult(false, "Account not found");
        }

        if (!validateAmount(amount)) {
            return new TransactionResult(false, "Invalid transaction amount");
        }

        if (account.getStatus().equals("Closed")) {
            return new TransactionResult(false, "Cannot deposit to closed account");
        }

        if (account.getStatus().equals("Suspended")) {
            return new TransactionResult(false, "Account is suspended");
        }

        boolean success = account.deposit(amount);
        if (success) {
            return new TransactionResult(true, "Deposit successful. New balance: " + account.getBalance());
        } else {
            return new TransactionResult(false, "Deposit failed");
        }
    }

    
    public TransactionResult processWithdrawal(Account account, double amount) {
        if (account == null) {
            return new TransactionResult(false, "Account not found");
        }

        if (!validateAmount(amount)) {
            return new TransactionResult(false, "Invalid transaction amount");
        }

        if (account.getStatus().equals("Closed")) {
            return new TransactionResult(false, "Cannot withdraw from closed account");
        }

        if (account.getStatus().equals("Suspended")) {
            return new TransactionResult(false, "Account is suspended. Withdrawals not allowed");
        }

        if (amount > account.getBalance()) {
            return new TransactionResult(false, "Insufficient funds");
        }

        boolean success = account.withdraw(amount);
        if (success) {
            return new TransactionResult(true, "Withdrawal successful. New balance: " + account.getBalance());
        } else {
            return new TransactionResult(false, "Withdrawal failed");
        }
    }

    
    public TransactionResult processTransfer(Account fromAccount, Account toAccount, double amount) {
        if (fromAccount == null || toAccount == null) {
            return new TransactionResult(false, "One or both accounts not found");
        }

        if (!validateAmount(amount)) {
            return new TransactionResult(false, "Invalid transaction amount");
        }

        if (fromAccount.getStatus().equals("Closed") || toAccount.getStatus().equals("Closed")) {
            return new TransactionResult(false, "Cannot transfer to/from closed account");
        }

        if (fromAccount.getStatus().equals("Suspended")) {
            return new TransactionResult(false, "Source account is suspended");
        }

        if (amount > fromAccount.getBalance()) {
            return new TransactionResult(false, "Insufficient funds for transfer");
        }

        boolean success = fromAccount.transfer(amount, toAccount);
        if (success) {
            return new TransactionResult(true, "Transfer successful. New balance: " + fromAccount.getBalance());
        } else {
            return new TransactionResult(false, "Transfer failed");
        }
    }

    
    public static class TransactionResult {
        private boolean success;
        private String message;

        public TransactionResult(boolean success, String message) {
            this.success = success;
            this.message = message;
        }

        public boolean isSuccess() {
            return success;
        }

        public String getMessage() {
            return message;
        }
    }
}


