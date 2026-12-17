package bank;

import java.awt.EventQueue;
import javax.swing.JOptionPane;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DepositGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldEnterAccountNumber;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private Bank bank;
	private BankAccount account;

	
	public DepositGUI(Bank bank) {
		this.bank = bank;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel labelEnterAccountNumber = new JLabel("Enter Account Number:");
		labelEnterAccountNumber.setBounds(38, 24, 168, 26);
		contentPane.add(labelEnterAccountNumber);
		
		textFieldEnterAccountNumber = new JTextField();
		textFieldEnterAccountNumber.setBounds(199, 24, 130, 26);
		contentPane.add(textFieldEnterAccountNumber);
		textFieldEnterAccountNumber.setColumns(10);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int accountNum = Integer.parseInt(textFieldEnterAccountNumber.getText());

				account = bank.findAccount(accountNum);

				if (account != null) {
				    textField_1.setText(account.getName());
				    textField_2.setText(String.valueOf(account.getBalance()));
				}
				else {
				    textField_1.setText("");
				    textField_2.setText("");
				    JOptionPane.showMessageDialog(null, "Account not found");
				}
			}
		});
		btnSearch.setBounds(327, 24, 117, 29);
		contentPane.add(btnSearch);
		
		JPanel depositPanel = new JPanel();
		depositPanel.setBounds(22, 62, 406, 189);
		contentPane.add(depositPanel);
		depositPanel.setLayout(null);
		
		JLabel labelName = new JLabel("Name:");
		labelName.setBounds(17, 6, 133, 23);
		depositPanel.add(labelName);
		
		JLabel labelBalance = new JLabel("Balance:");
		labelBalance.setBounds(17, 41, 133, 23);
		depositPanel.add(labelBalance);
		
		JLabel labelAmountToDeposit = new JLabel("Amount to Deposit");
		labelAmountToDeposit.setBounds(17, 118, 134, 23);
		depositPanel.add(labelAmountToDeposit);
		
		JButton btnDeposit = new JButton("Deposit");
		btnDeposit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			if (account != null) {
			    double amount = Double.parseDouble(textField.getText());

			    if (amount > 0) {
			        account.deposit(amount);
			        textField_2.setText(String.valueOf(account.getBalance()));

			        JOptionPane.showMessageDialog(null, "Deposit successful");
			        dispose();
			    }
			    else {
			        JOptionPane.showMessageDialog(null, "Invalid amount");
			    }
			}
			else {
			    JOptionPane.showMessageDialog(null, "Please search for an account first");
			}
				}
			
		});
		btnDeposit.setBounds(116, 154, 117, 29);
		depositPanel.add(btnDeposit);
		
		textField = new JTextField();
		textField.setBounds(210, 116, 130, 26);
		depositPanel.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setEditable(false);
		textField_1.setBounds(73, 4, 130, 26);
		depositPanel.add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setEditable(false);
		textField_2.setBounds(73, 41, 130, 26);
		depositPanel.add(textField_2);
		textField_2.setColumns(10);

	}
}
