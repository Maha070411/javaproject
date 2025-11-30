package Banking;
import java.util.*;

public class BankServices {

    public List<BankAccountFields<Integer, String, Float>> li = new ArrayList<>();
    public void setAccounts(List<BankAccountFields<Integer, String, Float>> accounts) {
        this.li = accounts;
    }

    public BankAccountFields findAccount(int accNo) {
        for (BankAccountFields b : li) {
            if (b.getAccountNumber().equals(accNo)) {
                return b;   
            }
        }
        return null; 
    }

    public void deposit(int accNo, float amount) {
    	BankAccountFields<Integer, String, Float> acc = findAccount(accNo);
        if (acc != null) {
            acc.setBalance(acc.getBalance() + amount);
            System.out.println("Deposited: " + amount);
            System.out.println("New Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }

    public void withdraw(int accNo, float amount) {
    	BankAccountFields<Integer, String, Float> acc = findAccount(accNo);
        if (acc != null) {
            if (acc.getBalance() >= amount) {
                acc.setBalance(acc.getBalance() - amount);
                System.out.println("Withdrawn: " + amount);
                System.out.println("New Balance: " + acc.getBalance());
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Account not found.");
        }
    }
}
