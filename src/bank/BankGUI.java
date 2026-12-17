package bank;

import java.awt.EventQueue;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BankGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Bank bank = new Bank();


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BankGUI frame = new BankGUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public BankGUI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		addWindowListener(new WindowAdapter( ) {
			public void windowClosing(WindowEvent e) {
				bank.saveAccounts();
			}
		});
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel labelBankingApplication = new JLabel("Banking Application");
		labelBankingApplication.setBounds(157, 19, 172, 35);
		contentPane.add(labelBankingApplication);
		
		JButton btnCreateAccount = new JButton("Create Account");
		btnCreateAccount.addActionListener(new BankActionHandler(bank)); 
		btnCreateAccount.setBounds(33, 66, 149, 49);
		contentPane.add(btnCreateAccount);
		
		JButton btnFindAccount = new JButton("Find Account");
		btnFindAccount.addActionListener(new BankActionHandler(bank)); 
		btnFindAccount.setBounds(245, 66, 149, 49);
		contentPane.add(btnFindAccount);
		
		JButton btnDeposit = new JButton("Deposit");
		btnDeposit.addActionListener(new BankActionHandler(bank)); 
		btnDeposit.setBounds(33, 139, 149, 49);
		contentPane.add(btnDeposit);
		
		JButton btnWithdraw = new JButton("Withdraw");
		btnWithdraw.addActionListener(new BankActionHandler(bank)); 
		btnWithdraw.setBounds(245, 139, 149, 49);
		contentPane.add(btnWithdraw);
		
		JButton btnCloseAccount = new JButton("Close Account");
		btnCloseAccount.addActionListener(new BankActionHandler(bank)); 
		btnCloseAccount.setBounds(146, 200, 149, 50);
		contentPane.add(btnCloseAccount);

	}
}
