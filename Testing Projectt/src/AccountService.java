import java.util.HashMap;
import java.util.Map;


public class AccountService {
    private Map<String, Account> accounts;

    public AccountService() {
        this.accounts = new HashMap<>();
    }

    
    public Account createAccount(String accountNumber, String clientName, double initialBalance) {
        Account account = new Account(accountNumber, clientName, initialBalance, "Unverified");
        accounts.put(accountNumber, account);
        return account;
    }

    
    public boolean verifyAccount(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account != null && account.getStatus().equals("Unverified")) {
            account.setStatus("Verified");
            return true;
        }
        return false;
    }

    
    public boolean suspendAccount(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account != null && (account.getStatus().equals("Verified") || account.getStatus().equals("Unverified"))) {
            account.setStatus("Suspended");
            return true;
        }
        return false;
    }

    
    public boolean closeAccount(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account != null && !account.getStatus().equals("Closed")) {
            account.setStatus("Closed");
            return true;
        }
        return false;
    }

    
    public boolean appealSuspension(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account != null && account.getStatus().equals("Suspended")) {
            account.setStatus("Verified");
            return true;
        }
        return false;
    }

    
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    
    public boolean processDeposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            return account.deposit(amount);
        }
        return false;
    }

    
    public boolean processWithdrawal(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            return account.withdraw(amount);
        }
        return false;
    }

    
    public boolean processTransfer(String fromAccountNumber, String toAccountNumber, double amount) {
        Account fromAccount = accounts.get(fromAccountNumber);
        Account toAccount = accounts.get(toAccountNumber);
        if (fromAccount != null && toAccount != null) {
            return fromAccount.transfer(amount, toAccount);
        }
        return false;
    }
}


