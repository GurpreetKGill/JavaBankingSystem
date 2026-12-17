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

public class WithdrawGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldEnterAccountNumber;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textFieldAmountToWithdraw;
	private Bank bank;
	private BankAccount account;

	public WithdrawGUI(Bank bank) {
		this.bank = bank;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel labelEnterAccountNumber = new JLabel("Enter Account Number:");
		labelEnterAccountNumber.setBounds(26, 18, 157, 25);
		contentPane.add(labelEnterAccountNumber);
		
		textFieldEnterAccountNumber = new JTextField();
		textFieldEnterAccountNumber.setBounds(185, 17, 130, 26);
		contentPane.add(textFieldEnterAccountNumber);
		textFieldEnterAccountNumber.setColumns(10);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int accountNum = Integer.parseInt(textFieldEnterAccountNumber.getText());

				account = bank.findAccount(accountNum);

				if (account != null) {
				    textField.setText(account.getName());
				    textField_1.setText(String.valueOf(account.getBalance()));
				}
				else {
				    textField.setText("");
				    textField_1.setText("");
				    JOptionPane.showMessageDialog(null, "Account not found");
				}
			}
		});
		btnSearch.setBounds(327, 17, 117, 29);
		contentPane.add(btnSearch);
		
		JPanel withdrawPanel = new JPanel();
		withdrawPanel.setBounds(31, 72, 387, 172);
		contentPane.add(withdrawPanel);
		withdrawPanel.setLayout(null);
		
		JLabel labelName = new JLabel("Name:");
		labelName.setBounds(21, 20, 61, 16);
		withdrawPanel.add(labelName);
		
		JLabel labelBalance = new JLabel("Balance:");
		labelBalance.setBounds(21, 48, 61, 16);
		withdrawPanel.add(labelBalance);
		
		JLabel labelAmountToWithdraw = new JLabel("Amount to Withdraw");
		labelAmountToWithdraw.setBounds(21, 104, 151, 21);
		withdrawPanel.add(labelAmountToWithdraw);
		
		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(135, 15, 130, 26);
		withdrawPanel.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setEditable(false);
		textField_1.setBounds(135, 43, 130, 26);
		withdrawPanel.add(textField_1);
		textField_1.setColumns(10);
		
		textFieldAmountToWithdraw = new JTextField();
		textFieldAmountToWithdraw.setBounds(184, 99, 130, 26);
		withdrawPanel.add(textFieldAmountToWithdraw);
		textFieldAmountToWithdraw.setColumns(10);
		
		JButton btnWithdraw = new JButton("Withdraw");
		btnWithdraw.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        if (account != null) {
		            double amount = Double.parseDouble(
		                textFieldAmountToWithdraw.getText());

		            if (amount > 0 && amount <= account.getBalance()) {
		                account.withdrawal(amount);
		                textField_1.setText(String.valueOf(account.getBalance()));

		                JOptionPane.showMessageDialog(null, "Withdrawal successful");
		                dispose();
		            }
		            else {
		                JOptionPane.showMessageDialog(null, "Invalid amount or insufficient funds");
		            }
		        }
		        else {
		            JOptionPane.showMessageDialog(null, "Please search for an account first");
		        }
		    }
		});

		btnWithdraw.setBounds(95, 137, 117, 29);
		withdrawPanel.add(btnWithdraw);

	}

}
