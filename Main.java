package Banking;
import java.util.*;

public class Main {
	public static void main(String[] args) {
		BankServices bs=new BankServices();
		List<BankAccountFields<Integer, String, Float>> l1= new ArrayList<>();
		l1.add(new BankAccountFields<>(123,"maha",2.5f));
		l1.add(new BankAccountFields<>(321,"harini",5.6f));
		bs.setAccounts(l1);  
		bs.withdraw(123,1.5f);
		bs.deposit(321,3.4f);
	}
}
