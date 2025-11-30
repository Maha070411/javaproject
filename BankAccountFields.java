package Banking;

public class BankAccountFields<K,T,V>{
	K accountNumber;
	T accountName;
	V balance;
	public BankAccountFields(K accountNumber, T accountName, V balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountName = accountName;
		this.balance = balance;
	}
	public K getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(K accountNumber) {
		this.accountNumber = accountNumber;
	}
	public T getAccountName() {
		return accountName;
	}
	public void setAccountName(T accountName) {
		this.accountName = accountName;
	}
	public V getBalance() {
		return balance;
	}
	public void setBalance(V balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "BankAccountFields [accountNumber=" + accountNumber + ", accountName=" + accountName + ", balance="
				+ balance + "]";
	}
	

}
