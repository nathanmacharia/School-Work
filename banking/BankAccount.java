
package banking;

public class BankAccount {


    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    
    public BankAccount() {
        accountNumber = "DEFAULT-001";
        accountHolder = "Unknown";
        accountType = "Savings";
        balance = 0;
    }

    
    public BankAccount(String number, String holder,
                       String type, double initialBalance) {

        this();

        setAccountNumber(number);
        setAccountHolder(holder);
        setAccountType(type);

        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            System.out.println("Invalid initial balance.");
        }
    }

   
    public void setAccountNumber(String number) {
        if (number != null && !number.trim().isEmpty()) {
            accountNumber = number;
        } else {
            System.out.println("Invalid account number.");
        }
    }

    public void setAccountHolder(String holder) {
        if (holder != null && !holder.trim().isEmpty()) {
            accountHolder = holder;
        } else {
            System.out.println("Invalid account holder.");
        }
    }

    public void setAccountType(String type) {
        if (type != null &&
            (type.equalsIgnoreCase("Savings") ||
             type.equalsIgnoreCase("Current"))) {

            accountType = type;
        } else {
            System.out.println("Invalid account type.");
        }
    }

    
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

   
    public boolean deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    
    public boolean withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }

   
    public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}

