import java.util.*;
class ATM {
    private double balance = 10000000;
    private final ArrayList<String> history = new ArrayList<>();
    private int pin = 2444; 
    private final long accountNumber = 7488079565L;
    Scanner sc = new Scanner(System.in);
    public boolean login()
{
    System.out.print("Enter Account Number: ");
    long acc = sc.nextLong();
    System.out.print("Enter PIN: ");
    int enteredPin = sc.nextInt();
    if (acc == accountNumber && enteredPin == pin) 
    {
        System.out.println("Login Successful\n");
        return true;
    }
     else 
    {
        System.out.println("Invalid Account Number or PIN");
        return false;
    }
}
private boolean verifyPin() 
{
    System.out.print("Enter PIN: ");
    int enteredPin = sc.nextInt();
    if (enteredPin == pin) 
    {
        return true;
    }
     else
    {
        System.out.println("Incorrect PIN");
        return false;
    }
}
    public void checkBalance() 
    {
        System.out.println("Balance: " + balance);
        history.add("Checked Balance: " + balance);
    }
  public void deposit() 
  {
    if (!verifyPin()) return; 
    System.out.print("Enter amount to deposit: ");
    double amount = sc.nextDouble();
    balance += amount;
    System.out.println("Deposited: " + amount);
    System.out.println("Updated Balance: " + balance);
    history.add("Deposited: " + amount + " | Balance: " + balance);
}
   public void withdraw() 
   {
    if (!verifyPin()) return; 
    System.out.print("Enter amount to withdraw: ");
    double amount = sc.nextDouble();
    if (amount > balance) 
    {
        System.out.println("Insufficient Balance");
    } 
    else 
    {
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
        System.out.println("Updated Balance: " + balance);
        history.add("Withdrawn: " + amount + " | Balance: " + balance);
    }
}
    public void showHistory() 
    {
        System.out.println("\nTransaction History:");
        if (history.isEmpty()) 
        {
            System.out.println("No transactions yet");
        } else {
            for (String h : history) 
            {
                System.out.println(h);
            }
        }
    }
    public void changePin() 
    {
        System.out.print("Enter current PIN: ");
        int oldPin = sc.nextInt();
        if (oldPin == pin) {
            System.out.print("Enter new PIN: ");
            int newPin = sc.nextInt();
            System.out.print("Confirm new PIN: ");
            int confirmPin = sc.nextInt();
            if (newPin == confirmPin) 
            {
                pin = newPin;
                System.out.println("PIN changed successfully");
                history.add("PIN changed");
            }
            else 
            {
                System.out.println("PIN mismatch");
            }
        } 
        else 
        {
            System.out.println("Incorrect current PIN");
        }
    }
    public long getAccountNumber() 
    {
        return accountNumber;
    }
}
public class ATMProject 
{
    public static void main(String[] args) 
    {
        ATM atm = new ATM();
        if (!atm.login()) return;
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> atm.checkBalance();
                case 2 -> atm.deposit();
                case 3 -> atm.withdraw();
                case 4 -> atm.showHistory();
                case 5 -> atm.changePin();
                case 6 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid choice");
            }
        } 
        while (choice != 6);
    }
}