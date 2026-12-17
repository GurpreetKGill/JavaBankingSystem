package bank;

import java.awt.EventQueue;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;

public class CloseAccountGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldEnterAccountNumber;
	private Bank bank;

	/**
	 * Create the frame.
	 */
	public CloseAccountGUI(Bank bank) {
		this.bank = bank;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel labelCloseAccount = new JLabel("Close Account");
		labelCloseAccount.setBounds(6, 6, 119, 30);
		contentPane.add(labelCloseAccount);
		
		JLabel labelEnterAccountNumber = new JLabel("Enter Account Number:");
		labelEnterAccountNumber.setBounds(29, 99, 170, 16);
		contentPane.add(labelEnterAccountNumber);
		
		JButton btnCloseAccount = new JButton("Close Account");
		btnCloseAccount.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        int accountNum = Integer.parseInt(
		            textFieldEnterAccountNumber.getText());

		        if (bank.closeAccount(accountNum)) {
		            JOptionPane.showMessageDialog(null,
		                "Account closed successfully");
		        }
		        else {
		            JOptionPane.showMessageDialog(null,
		                "Account not found");
		        }
		    }
		});
		btnCloseAccount.setBounds(143, 175, 117, 29);
		contentPane.add(btnCloseAccount);
		
		textFieldEnterAccountNumber = new JTextField();
		textFieldEnterAccountNumber.setBounds(230, 94, 130, 26);
		contentPane.add(textFieldEnterAccountNumber);
		textFieldEnterAccountNumber.setColumns(10);

	}

}
