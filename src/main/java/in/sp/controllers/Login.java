package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.sp.dbcon.Db_Connect;
import in.sp.model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


// Annotation
@WebServlet("/loginform")
public class Login extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req , HttpServletResponse resp) throws ServletException , IOException 
	{
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
//		Get Login form Elements
		String myemail = req.getParameter("email1");
		String mypass = req.getParameter("pass1");
		
//		DATABASE 
		try {
			Connection con = Db_Connect.getConnection();
			
//			SQL QUERY
			String select_query = "SELECT * FROM register where email = ? AND password = ? " ;
			PreparedStatement ps = con.prepareStatement(select_query);
			ps.setString(1, myemail);
			ps.setString(2, mypass);
			
//			Return Result set 
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{   
//				HttpSession
				HttpSession session = req.getSession();
//			    USING MODEL CLASS
				User user = new User();
				user.setName(rs.getString("name"));
				user.setEmail(myemail);
				user.setGender(rs.getString("gender"));
				
				session.setAttribute("user", user);
				
				
				/*	session.setAttribute("name_key", rs.getString("name"));
				session.setAttribute("email_key", myemail);
				session.setAttribute("gender_key", rs.getString("gender"));
				*/
				out.println("<h3 style = 'color : green;'>User Logged in Successfully</h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
				rd.include(req, resp);
				
				
			}
			else
			{   out.println("<h3 style = 'color : red ;'>Login Credentials not Matched </h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/login.html");
				rd.include(req, resp);
				
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
