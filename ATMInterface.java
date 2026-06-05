import java.util.Scanner;

// Class to represent bank account
class BankAccount {
    private double balance;
    
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("✅ Rs." + amount + " deposited successfully!");
        } else {
            System.out.println("❌ Invalid deposit amount!");
        }
    }
    
    public boolean withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Rs." + amount + " withdrawn successfully!");
            return true;
        } else if(amount > balance) {
            System.out.println("❌ Insufficient balance! Current balance: Rs." + balance);
            return false;
        } else {
            System.out.println("❌ Invalid withdrawal amount!");
            return false;
        }
    }
}

// Main ATM Interface class
public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(10000.0); // Starting balance Rs.10000
        
        System.out.println("🏦 WELCOME TO CODSOFT BANK ATM 🏦");
        
        while(true) {
            System.out.println("\n======== ATM MENU ========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("==========================");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.println("💰 Current Balance: Rs." + account.getBalance());
                    break;
                    
                case 2:
                    System.out.print("Enter amount to deposit: Rs.");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    System.out.println("💰 New Balance: Rs." + account.getBalance());
                    break;
                    
                case 3:
                    System.out.print("Enter amount to withdraw: Rs.");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    System.out.println("💰 New Balance: Rs." + account.getBalance());
                    break;
                    
                case 4:
                    System.out.println("🙏 Thank you for using CODSOFT Bank ATM!");
                    System.out.println("Have a great day!");
                    sc.close();
                    return;
                    
                default:
                    System.out.println("❌ Invalid choice! Please select 1-4");
            }
        }
    }
}