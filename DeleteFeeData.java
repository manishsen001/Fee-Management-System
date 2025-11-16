package gui;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;
import java.awt.event.ActionEvent;

public class DeleteFeeData extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtrn;
	private JTextField txtname;
	private JTextField txttf;
	private JTextField txtdf;
	private JTextField txtrf;
	int rn=0,rn1=0;
	String name="";
	int rf=0,df=0,tf=0;
	int tf1=0,df1=0;
	String str="";
	int r=0;
	/**
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteFeeData frame = new DeleteFeeData();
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
	public DeleteFeeData() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Roll No");
		lblNewLabel.setBounds(49, 6, 61, 16);
		contentPane.add(lblNewLabel);
		
		txtrn = new JTextField();
		txtrn.setBounds(257, 1, 130, 26);
		contentPane.add(txtrn);
		txtrn.setColumns(10);
		
		JButton Search = new JButton("Search 🔎");
		Search.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
				 	Class.forName("com.mysql.cj.jdbc.Driver"); 
			    	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ims","root","hxrsh_5566");
			    	Statement st=con.createStatement();
			    	System.out.println("We are conected");
			    	
			    	rn= Integer.parseInt(txtrn.getText());
				    String str="Select * from fee where roll_no="+rn+"";
				    
				   
				    
				    
				    
			    	ResultSet res;
				    res=st.executeQuery(str);
				    if(res.next())
				    {
				    

			    		name=res.getString("name");
			    		txtname.setText(String.valueOf(name));

			    		rn=Integer.parseInt(res.getString("roll_no"));
			    		txtrn.setText(String.valueOf(rn));
			    		
			    		tf=Integer.parseInt(res.getString("total_fee"));
			    		txttf.setText(String.valueOf(tf));
			    		
			    		df=Integer.parseInt(res.getString("deposit_fee"));
			    		txtdf.setText(String.valueOf(df));
			    		
			    		rf=Integer.parseInt(res.getString("remaining_fee"));
			    		
			    		txtrf.setText(String.valueOf(rf));
			    		
						//lblmsg.settext("Record Updated Successfully");
				    }
				    
				    
				    else
				    {
				        
				    }
					
					
					
					
				}
				
				catch(Exception ex)
				{
			  System.out.println(ex);
			
			
			
				}
			
			}

			
		});
		Search.setBounds(126, 37, 117, 29);
		contentPane.add(Search);
		
		JLabel lblNewLabel_1 = new JLabel("Student Name");
		lblNewLabel_1.setBounds(49, 77, 101, 16);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_3 = new JLabel("Total Fees");
		lblNewLabel_3.setBounds(49, 110, 101, 16);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Deposit Fee");
		lblNewLabel_4.setBounds(49, 138, 101, 16);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Remaining Fee");
		lblNewLabel_5.setBounds(49, 173, 117, 16);
		contentPane.add(lblNewLabel_5);
		
		JButton btnNewButton_1 = new JButton("Delete Data ⌦ ");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					 Class.forName("com.mysql.cj.jdbc.Driver"); 
				    	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ims","root","hxrsh_5566");
				    	Statement st=con.createStatement();
				    	
				    	
				    	Scanner sc=new Scanner(System.in);
				    	System.out.println("Are you sure to Delete Record[y/n]");
				    	
				    	char ans=sc.nextLine().charAt(0);
				    	
				    	if(ans=='Y'|| ans=='y')
				    	{
				    		String str="delete from fee where roll_no ="+rn+"";
				    		int r=st.executeUpdate(str);
				    		if(r>0)
				    		{
				    			System.out.println("Record deleted");
				    		}
				    		
				    	
				    	else {
				    		System.out.println("Record not inserted");
				    	}
				    	}
				    	else
				    	{
				    		System.out.println("Ok no problem");
				    	}
					
				}
				catch(Exception ex)
				{
					
					
				}
				

				
				
			}
		});
		btnNewButton_1.setBounds(87, 225, 141, 29);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Cancel");
		btnNewButton_2.setBounds(276, 225, 117, 29);
		contentPane.add(btnNewButton_2);
		
		txtname = new JTextField();
		txtname.setBounds(257, 67, 130, 26);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		txttf = new JTextField();
		txttf.setBounds(257, 105, 130, 26);
		contentPane.add(txttf);
		txttf.setColumns(10);
		
		txtdf = new JTextField();
		txtdf.setBounds(257, 133, 130, 26);
		contentPane.add(txtdf);
		txtdf.setColumns(10);
		
		txtrf = new JTextField();
		txtrf.setBounds(257, 168, 130, 26);
		contentPane.add(txtrf);
		txtrf.setColumns(10);
	}
}
