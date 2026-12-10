
package banking;

public class Main {

    public static void main(String[] args) {

        
        BankAccount account1 = new BankAccount(
            "ACC001", "Nathan", "Savings", 5000
        );

        BankAccount account2 = new BankAccount(
            "ACC002", "John", "Current", 3000
        );

        
        System.out.println("===== ACCOUNT 1 INFORMATION =====");

        System.out.println("Account Number: " +
                account1.getAccountNumber());

        System.out.println("Account Holder: " +
                account1.getAccountHolder());

        System.out.println("Account Type: " +
                account1.getAccountType());

        System.out.println("Balance: " +
                account1.getBalance());

        
        System.out.println("\n===== MODIFYING ACCOUNT 2 =====");

        account2.setAccountHolder("James");
        account2.setAccountType("Savings");

        
        System.out.println("\n===== DEPOSIT TEST =====");

        if (account1.deposit(2000)) {
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Deposit failed. Amount must be positive.");
        }

       
        System.out.println("\n===== WITHDRAWAL TEST =====");

        if (account1.withdraw(1000)) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal failed. Check amount or balance.");
        }

        
        System.out.println("\n===== INVALID TRANSACTION TEST =====");

        if (!account1.deposit(-500)) {
            System.out.println("Deposit failed: Amount must be positive.");
        }

        if (!account1.withdraw(100000)) {
            System.out.println("Withdrawal failed: Insufficient balance or invalid amount.");
        }

        
        System.out.println("\n===== FINAL ACCOUNT DETAILS =====");

        System.out.println("\nAccount 1:");
        account1.displayAccountDetails();

        System.out.println("\nAccount 2:");
        account2.displayAccountDetails();
    }
}

