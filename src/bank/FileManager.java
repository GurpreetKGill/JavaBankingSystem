package bank;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class FileManager {
	
	private static final String FILE_NAME = "accounts.txt";
	
	public void saveAccounts(ArrayList<BankAccount> accounts) {
	    try {
	        PrintWriter writer = new PrintWriter(FILE_NAME);

	        for (BankAccount account : accounts) {
	            writer.println(account.getAccountNum());
	            writer.println(account.getName());
	            writer.println(account.getAddress());
	            writer.println(account.getCity());
	            writer.println(account.getBalance());
	        }

	        writer.close();
	    }
	    catch (IOException e) {
	        System.out.println("Error saving accounts");
	    }
	}
	
	public ArrayList<BankAccount> loadAccounts() {

	    ArrayList<BankAccount> accounts = new ArrayList<>();

	    try {
	        File file = new File(FILE_NAME);

	        if (file.exists()) {
	            Scanner reader = new Scanner(file);

	            while (reader.hasNextLine()) {
	                int accountNum = Integer.parseInt(reader.nextLine());
	                String name = reader.nextLine();
	                String address = reader.nextLine();
	                String city = reader.nextLine();
	                double balance = Double.parseDouble(reader.nextLine());

	                BankAccount account = new BankAccount(name, address, city, balance, accountNum);

	                accounts.add(account);
	            }

	            reader.close();
	        }
	    }
	    catch (IOException e) {
	        System.out.println("Error loading accounts");
	    }

	    return accounts;
	}
	

}
