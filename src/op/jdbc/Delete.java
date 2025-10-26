package op.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Delete {

	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Load and Register the Driver..");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/consis","root","dbms");
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int no=s.nextInt();
	
		PreparedStatement ps=con.prepareStatement("delete from Student where Roll=?");
		ps.setInt(1, no);
		int count=ps.executeUpdate();
		if(count>0)
		{
			System.out.println("Deleted successfully.");
		}
		else
		{
			System.out.println("failed to Deleted successfully.");
		}
		

	}

}
