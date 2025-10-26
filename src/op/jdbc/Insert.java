package op.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class Insert {

	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Load and Register the Driver..");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/consis","root","dbms");
		PreparedStatement ps=con.prepareStatement("insert into Student values(?,?,?,?,?)");
		Scanner s=new Scanner(System.in);
		char c =' ';
	
	
		do
		{
			System.out.println("Enter the Roll:");
			int Roll=s.nextInt();
			s.nextLine();
			
		System.out.println("Enter the Name:");
		String Name=s.nextLine();
		System.out.println("Enter the Email:");
		String email=s.nextLine();
		System.out.println("Enter the Phone No:");
		Long phone=s.nextLong();
		s.nextLine();
		System.out.println("Enter the Branch:");
		String branch=s.nextLine();
		
		ps.setInt(1, Roll);
		ps.setString(2, Name);
		ps.setString(3, email);
		ps.setLong(4, phone);
		ps.setString(5,branch);
		int count=ps.executeUpdate();
		if(count>0)
		{
			System.out.println("Inserted successfully...");
		}
		else
		{
			System.out.println("Failed to insert..");
		}
		
		System.out.println("Do you want insert another Press Y Or y..");
		 c=s.next().charAt(0);
		}
		while(c=='Y' || c=='y');
		{
			
		}
		
	}

}
