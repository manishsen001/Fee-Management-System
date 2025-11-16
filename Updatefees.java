package gui;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import java.awt.event.MouseMotionAdapter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.util.*;


public class Updatefees extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel_1;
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
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Updatefees frame = new Updatefees();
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
	public Updatefees() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 589, 434);
		contentPane = new JPanel();
		contentPane.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
			}
		});
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel_1 = new JLabel("Roll No:-");
		lblNewLabel_1.setBounds(60, 10, 91, 16);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setBounds(60, 77, 61, 16);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_2 = new JLabel("Total Fee");
		lblNewLabel_2.setBounds(60, 105, 61, 16);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Deposit Fee");
		lblNewLabel_3.setBounds(60, 133, 91, 16);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Remaining Fee");
		lblNewLabel_4.setBounds(60, 192, 91, 16);
		contentPane.add(lblNewLabel_4);
		
		txtrn = new JTextField();
		txtrn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			
			}});
		txtrn.setBounds(236, 5, 130, 26);
		contentPane.add(txtrn);
		txtrn.setColumns(10);
		
		txtname = new JTextField();
		txtname.setBounds(236, 72, 130, 26);
		contentPane.add(txtname);
		txtname.setColumns(10);
		
		txttf = new JTextField();
		txttf.setBounds(236, 100, 130, 26);
		contentPane.add(txttf);
		txttf.setColumns(10);
		
		txtdf = new JTextField();
		txtdf.setBounds(236, 128, 130, 26);
		contentPane.add(txtdf);
		txtdf.setColumns(10);
		
		txtrf = new JTextField();
		txtrf.setBounds(250, 187, 130, 26);
		contentPane.add(txtrf);
		txtrf.setColumns(10);
		
		JButton btnNewButton = new JButton("Search");
		btnNewButton.addActionListener(new ActionListener() {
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
		btnNewButton.setBounds(366, 3, 162, 32);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("cal");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				tf= Integer.parseInt(txttf.getText());
				 df=Integer.parseInt(txtdf.getText());
				 rf=tf-df;
				 txtrf.setText(String.valueOf(rf));
				
				
			}
		});
		btnNewButton_1.setBounds(246, 155, 130, 29);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Update");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				  try
				  {

						 Class.forName("com.mysql.cj.jdbc.Driver"); 
					    	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ims","root","hxrsh_5566");
					    	Statement st=con.createStatement();
					    	System.out.println("We are conected");
					    	
					    	String name=txtname.getText();
					    	tf= Integer.parseInt(txttf.getText());
							 df=Integer.parseInt(txtdf.getText());
							 rf=Integer.parseInt(txtrf.getText());
							
							str="update fee set name='"+name+"',total_fee="+tf+",deposit_fee="+df+", remaining_fee="+rf+" where roll_no="+rn+"";
							
							int r=st.executeUpdate(str);
							 if(r>0)
							 {
								 JOptionPane.showMessageDialog(null, "record updated");
							 }
							 else
							 {
								 
								 JOptionPane.showMessageDialog(null, "record  not updated");

							 }
					    	 
					    	
					    						  
					    
					  
					  
				  }
				  catch(Exception ex)
				  {
					   System.out.println(ex);
					  
				  }
			
			}
		});
		btnNewButton_2.setBounds(250, 240, 130, 29);
		contentPane.add(btnNewButton_2);
	}
}
