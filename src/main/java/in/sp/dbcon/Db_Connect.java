package in.sp.dbcon;

import java.sql.Connection;
import java.sql.DriverManager;

public class Db_Connect 
{
	public static Connection getConnection() 
	{
		Connection con = null ;
		try {
//			LOAD THE DRIVER
			Class.forName("com.mysql.cj.jdbc.Driver");
			
//			Create DB Connection
		    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mvc" ,"root" ,"yourdbpassword");
			
//			SQL 
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return con ;
	}
	
	
}
