package bank;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CreateAccountGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel textFieldAccountNumber;
	private JTextField textFieldOpeningBalance;
	private JTextField textFieldCity;
	private JTextField textFieldAddress;
	private JTextField textFieldName;
	private JTextField textField;
	private Bank bank;


	/**
	 * Create the frame.
	 */
	public CreateAccountGUI(Bank bank) {
		this.bank = bank;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		textFieldAccountNumber = new JPanel();
		textFieldAccountNumber.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(textFieldAccountNumber);
		textFieldAccountNumber.setLayout(null);
		
		JLabel labelAccountNo = new JLabel("Account Number:");
		labelAccountNo.setBounds(32, 6, 138, 23);
		textFieldAccountNumber.add(labelAccountNo);
		
		JLabel labelName = new JLabel("Name:");
		labelName.setBounds(32, 41, 138, 23);
		textFieldAccountNumber.add(labelName);
		
		JLabel labelAddress = new JLabel("Address:");
		labelAddress.setBounds(32, 87, 138, 23);
		textFieldAccountNumber.add(labelAddress);
		
		JLabel labelCity = new JLabel("City:");
		labelCity.setBounds(32, 130, 138, 23);
		textFieldAccountNumber.add(labelCity);
		
		JLabel labelOpeningBalance = new JLabel("Opening Balance:");
		labelOpeningBalance.setBounds(32, 173, 138, 23);
		textFieldAccountNumber.add(labelOpeningBalance);
		
		textFieldOpeningBalance = new JTextField();
		textFieldOpeningBalance.setBounds(239, 173, 130, 26);
		textFieldAccountNumber.add(textFieldOpeningBalance);
		textFieldOpeningBalance.setColumns(10);
		
		textFieldCity = new JTextField();
		textFieldCity.setBounds(239, 130, 130, 26);
		textFieldAccountNumber.add(textFieldCity);
		textFieldCity.setColumns(10);
		
		textFieldAddress = new JTextField();
		textFieldAddress.setBounds(239, 87, 130, 26);
		textFieldAccountNumber.add(textFieldAddress);
		textFieldAddress.setColumns(10);
		
		textFieldName = new JTextField();
		textFieldName.setBounds(239, 41, 130, 26);
		textFieldAccountNumber.add(textFieldName);
		textFieldName.setColumns(10);
		
		JButton btnCreateAccount = new JButton("Create Account");
		btnCreateAccount.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name =  textFieldName.getText();
				String address = textFieldAddress.getText();
				String city = textFieldCity.getText();
				double balance = Double.parseDouble(textFieldOpeningBalance.getText());
				
				BankAccount account = bank.createAccount(name, address, city, balance);
				
				textField.setText(String.valueOf(account.getAccountNum()));
			}
		});
		btnCreateAccount.setBounds(121, 214, 161, 29);
		textFieldAccountNumber.add(btnCreateAccount);
		
		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(239, 4, 130, 26);
		textFieldAccountNumber.add(textField);
		textField.setColumns(10);

	}
}
