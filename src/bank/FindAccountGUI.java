package bank;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FindAccountGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTable tableAccounts;
	private Bank bank;

	
	public FindAccountGUI(Bank bank) {
		this.bank = bank;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel labelFindAccount = new JLabel("Find Account");
		labelFindAccount.setBounds(6, 6, 162, 32);
		contentPane.add(labelFindAccount);
		
		JLabel labelAccountNumber = new JLabel("Account Number:");
		labelAccountNumber.setBounds(6, 63, 129, 32);
		contentPane.add(labelAccountNumber);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int accountNum = Integer.parseInt(textField.getText());
				BankAccount account = bank.findAccount(accountNum);
				
				DefaultTableModel model = (DefaultTableModel) tableAccounts.getModel();
				
				model.setRowCount(0);
				
				if (account != null) {
					model.addRow(new Object[] {
							account.getAccountNum(),
							account.getName(),
							account.getCity(),
							account.getBalance()
			});
	}
				else {
					JOptionPane.showMessageDialog(null, "Account not found");
				}
				
			}
		});
		btnSearch.setBounds(327, 66, 117, 29);
		contentPane.add(btnSearch);
		
		textField = new JTextField();
		textField.setBounds(147, 65, 156, 29);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnShowAllAccounts = new JButton("Show All Accounts");
		btnShowAllAccounts.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel model = (DefaultTableModel) tableAccounts.getModel();
				
				model.setRowCount(0);
				
				for (BankAccount account : bank.getAllAccounts()) {
					model.addRow(new Object[] {
							account.getAccountNum(),
							account.getName(),
							account.getCity(),
							account.getBalance(),
							
					});
				}
			}

		});
		btnShowAllAccounts.setBounds(6, 93, 156, 38);
		contentPane.add(btnShowAllAccounts);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(6, 143, 438, 123);
		contentPane.add(scrollPane);
		
		tableAccounts = new JTable();
		tableAccounts.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Account Number", "Name", "City", "Balance"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		scrollPane.setViewportView(tableAccounts);

	}
}
