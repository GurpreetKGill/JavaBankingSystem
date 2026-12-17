package bank;

import java.util.ArrayList;

public class Bank {
	
	private ArrayList<BankAccount> accounts;
private FileManager fileManager;

    public Bank() {
    	fileManager = new FileManager();
        accounts = fileManager.loadAccounts();
    }

    public BankAccount createAccount(String name,
            String address, String city, double balance) {

        BankAccount account = new BankAccount(
                name, address, city, balance);
        
        while (findAccount(account.getAccountNum()) != null) {
        	account = new BankAccount(name, address, city, balance);
        }

        accounts.add(account);
        return account;
    }

    public BankAccount findAccount(int accountNum) {
        for (BankAccount account : accounts) {
            if (account.getAccountNum() == accountNum) {
                return account;
            }
        }
        return null;
    }

    public boolean closeAccount(int accountNum) {
        BankAccount account = findAccount(accountNum);

        if (account != null) {
            accounts.remove(account);
            return true;
        }
        return false;
    }

    public ArrayList<BankAccount> getAllAccounts() {
        return accounts;
    }
    
    public void saveAccounts() {
    	fileManager.saveAccounts(accounts);
    }
}

