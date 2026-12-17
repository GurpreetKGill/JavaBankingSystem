package bank;

public class BankAccount {

	private String name; 
	private String address;
	private String city;
	private double balance;
	private int accountNum;

	
	public BankAccount(String name, String address, String city, double balance) {
		this.name = name;
		this.address = address;
		this.city = city;
		this.balance = balance;
		accountNum = (int) (Math.random()	* 10000);
	}
	
	public BankAccount(String name, String address, String city, double balance, int accountNum) {
		this.name = name;
		this.address = address;
		this.city = city;
		this.balance = balance;
		this.accountNum = accountNum;
	}
	
	
	
	public int getAccountNum() {
		return accountNum;
	}
	
	public String getName() {
		return name;
	}
	
	public String getAddress() {
		return address;
	}
	
	public String getCity() {
		return city;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double num) {
		
		if (num <= 0) {
			System.out.println("Invalid Amount. Amount must be greater than 0.");
		}
		else {
		balance += num;
		}
	}
	
	public void withdrawal(double num) {
		
		if (num <=0) {
		System.out.println("Invalid Amount. Amount must be greater than 0.");
	}
		else if (num > balance) {
		System.out.println("Invalid Amount. Amount must be less than or equal to " + balance);
		}
		else {
		balance -= num;
		}
	}
	
	
}
