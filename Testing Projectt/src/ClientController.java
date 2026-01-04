
public class ClientController {
    private AccountService accountService;
    private TransactionProcessor transactionProcessor;

    public ClientController() {
        this.accountService = new AccountService();
        this.transactionProcessor = new TransactionProcessor();
    }

    public ClientController(AccountService accountService, TransactionProcessor transactionProcessor) {
        this.accountService = accountService;
        this.transactionProcessor = transactionProcessor;
    }

    
    public String handleDeposit(String accountNumber, double amount) {
        Account account = accountService.getAccount(accountNumber);
        if (account == null) {
            return "Error: Account not found";
        }

        TransactionProcessor.TransactionResult result = transactionProcessor.processDeposit(account, amount);
        return result.getMessage();
    }

    
    public String handleWithdrawal(String accountNumber, double amount) {
        Account account = accountService.getAccount(accountNumber);
        if (account == null) {
            return "Error: Account not found";
        }

        TransactionProcessor.TransactionResult result = transactionProcessor.processWithdrawal(account, amount);
        return result.getMessage();
    }

    
    public String handleTransfer(String fromAccountNumber, String toAccountNumber, double amount) {
        Account fromAccount = accountService.getAccount(fromAccountNumber);
        Account toAccount = accountService.getAccount(toAccountNumber);

        if (fromAccount == null) {
            return "Error: Source account not found";
        }
        if (toAccount == null) {
            return "Error: Target account not found";
        }

        TransactionProcessor.TransactionResult result = transactionProcessor.processTransfer(fromAccount, toAccount, amount);
        return result.getMessage();
    }

    
    public AccountInfo getAccountInfo(String accountNumber) {
        Account account = accountService.getAccount(accountNumber);
        if (account == null) {
            return null;
        }
        return new AccountInfo(account.getAccountNumber(), account.getClientName(), 
                             account.getBalance(), account.getStatus());
    }

    
    public String createAccount(String accountNumber, String clientName, double initialBalance) {
        if (accountService.getAccount(accountNumber) != null) {
            return "Error: Account already exists";
        }
        accountService.createAccount(accountNumber, clientName, initialBalance);
        return "Account created successfully";
    }

    
    public static class AccountInfo {
        private String accountNumber;
        private String clientName;
        private double balance;
        private String status;

        public AccountInfo(String accountNumber, String clientName, double balance, String status) {
            this.accountNumber = accountNumber;
            this.clientName = clientName;
            this.balance = balance;
            this.status = status;
        }

        public String getAccountNumber() { return accountNumber; }
        public String getClientName() { return clientName; }
        public double getBalance() { return balance; }
        public String getStatus() { return status; }
    }

    public AccountService getAccountService() {
        return accountService;
    }

    public TransactionProcessor getTransactionProcessor() {
        return transactionProcessor;
    }
}


