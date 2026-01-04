
public class Account {
    private double balance;
    private String status; // "Unverified", "Verified", "Suspended", "Closed"
    private String accountNumber;
    private String clientName;

    public Account(String accountNumber, String clientName, double initialBalance, String initialStatus) {
        this.accountNumber = accountNumber;
        this.clientName = clientName;
        this.balance = initialBalance;
        this.status = initialStatus;
    }

    public Account(double initialBalance, String initialStatus) {
        this("", "", initialBalance, initialStatus);
    }

    
    public boolean deposit(double amount) {
        if (status.equals("Closed") || amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    
    public boolean withdraw(double amount) {
        if (status.equals("Closed") || status.equals("Suspended")) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    
    public boolean transfer(double amount, Account targetAccount) {
        if (status.equals("Closed") || status.equals("Suspended")) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        if (targetAccount == null || targetAccount.getStatus().equals("Closed")) {
            return false;
        }
        if (this.withdraw(amount)) {
            return targetAccount.deposit(amount);
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }
}


