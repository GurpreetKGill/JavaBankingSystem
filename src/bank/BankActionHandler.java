package bank;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BankActionHandler implements ActionListener {
	
private Bank bank;

public BankActionHandler(Bank bank) {
	this.bank = bank;
}

public void actionPerformed(ActionEvent e) {
	String command = e.getActionCommand();
	
	if (command.equals("Create Account")) {
		CreateAccountGUI frame = new CreateAccountGUI(bank);
		frame.setVisible(true);
	}
	
	else if (command.equals("Find Account")) {
		FindAccountGUI frame = new FindAccountGUI(bank);
		frame.setVisible(true);
	}
	
	else if (command.equals("Deposit")) {
		DepositGUI frame = new DepositGUI(bank);
		frame.setVisible(true);
	}
	
	else if (command.equals("Withdraw")) {
		WithdrawGUI frame = new WithdrawGUI(bank);
		frame.setVisible(true);
	}
	
	else if (command.equals("Close Account")) {
		CloseAccountGUI frame = new CloseAccountGUI(bank);
		frame.setVisible(true);
	}
}

	
}
