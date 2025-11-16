package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class student_fee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtfno;
	private JTextField txtsno;
	private JTextField txtresult;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					student_fee frame = new student_fee();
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
	public student_fee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtfno = new JTextField();
		txtfno.setBounds(140, 6, 130, 26);
		contentPane.add(txtfno);
		txtfno.setColumns(10);
		
		txtsno = new JTextField();
		txtsno.setBounds(140, 63, 130, 26);
		contentPane.add(txtsno);
		txtsno.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Enter 1st no");
		lblNewLabel.setBounds(18, 11, 85, 16);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter 2nd no");
		lblNewLabel_1.setBounds(18, 68, 85, 16);
		contentPane.add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("+");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
				
				int a= Integer.parseInt(txtfno.getText());
				int b= Integer.parseInt(txtsno.getText());
				int c=a+b;
				txtresult.setText(String.valueOf(c));

				
			}
		});
		btnNewButton.setBounds(140, 122, 61, 29);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("result");
		lblNewLabel_2.setBounds(6, 187, 61, 16);
		contentPane.add(lblNewLabel_2);
		
		txtresult = new JTextField();
		txtresult.setBounds(79, 182, 130, 26);
		contentPane.add(txtresult);
		txtresult.setColumns(10);
		
		JButton btnNewButton_1 = new JButton("-");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int a= Integer.parseInt(txtfno.getText());
				int b= Integer.parseInt(txtsno.getText());
				int c= a-b;
				txtresult.setText(String.valueOf(c));
			}
		});
		btnNewButton_1.setBounds(269, 122, 61, 29);
		contentPane.add(btnNewButton_1);
	}
}
