package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import in.sp.dbcon.Db_Connect;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


// ANNOTATION
@WebServlet("/regform")
public class Register extends HttpServlet {
	protected void doPost(HttpServletRequest req , HttpServletResponse resp) throws ServletException , IOException
	{
		PrintWriter out = resp.getWriter(); 
		resp.setContentType("text/html");
//		Get Form Elements
		String myname = req.getParameter("name1");
		String myemail = req.getParameter("email1");
		String mypass = req.getParameter("pass1");
		String mygender = req.getParameter("gender1");
		
//		GET CONNECTION FROM DB_CONNECT.JAVA CLASS
		try {
			Connection con = Db_Connect.getConnection();
			
//			SQL QUERY
			String insert_sql_query = "INSERT INTO register values(?,?,?,?)" ;
		    PreparedStatement ps = con.prepareStatement(insert_sql_query);
		    
		    ps.setString(1, myname);
		    ps.setString(2, myemail);
		    ps.setString(3, mypass);
		    ps.setString(4, mygender);
		    
		    int rows = ps.executeUpdate();
		    if(rows > 0) {
		    	out.println("<h3 style = 'color :green;'>Registered Successfully🎊</h3>");
		    	RequestDispatcher rd = req.getRequestDispatcher("/login.html");
		    	rd.include(req, resp);
		    	
		    }
		    else {
		    	out.println("<h3 style = 'color:red;'>Registration Failed 😫</h3>");
		    	RequestDispatcher rd = req.getRequestDispatcher("/register.html");
		    	rd.include(req, resp);
		    }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}




















