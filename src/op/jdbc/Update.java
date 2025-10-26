package op.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Update {

	public static void main(String[] args)throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Load and Register the Driver..");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/consis","root","dbms");
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the String:");
		String name=s.nextLine();
		System.out.println("Enter the Number:");
		int no=s.nextInt();
		PreparedStatement ps=con.prepareStatement("update Student set name=?  where Roll=?");
		ps.setString(1, name);
		ps.setInt(2, no);
		int count=ps.executeUpdate();
		if(count>0)
		{
			System.out.println("Updated Successfully...");
		}
		else
		{
			System.out.println("Not Updated Successfully...");
		}
		

	}

}
