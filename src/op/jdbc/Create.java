package op.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.cj.jdbc.DatabaseMetaData;

public class Create 
{
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Load and Register the Driver..");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/consis","root","dbms");
		Statement st=con.createStatement();
		String q="create table Student(Roll int,name varchar(20),email varchar(30),phone int,branch varchar(20))";
		
		java.sql.DatabaseMetaData dbm = con.getMetaData();
        ResultSet tables = dbm.getTables(null, null, "Student", null);
        if (tables.next()) {
            System.out.println("Table 'Student' exists in the database.");
        } else {
            System.out.println("Table 'Student' not found.");
        }
		
		
	}

}
