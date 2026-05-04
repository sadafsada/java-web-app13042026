package com.codegnan.javaapp14042026.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
//@WebServlet(value = "/signup", loadOnStartup = 3)
public class SignupProcessServlet extends HttpServlet  {
	//public SignupProcessServlet() {
		//System.out.println("SignupProcessServlet()");
	//}
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("SignupProcessServlet: service()");
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		int id= Integer.parseInt(req.getParameter("id"));
		String firstName = req.getParameter("fname");
		String lastName = req.getParameter("lname");
		String dateOfJoining = req.getParameter("doj");
		String emailAddress = req.getParameter("emadd");
		String Password = req.getParameter("password");
		
		Connection dbConn = null;
		PreparedStatement dbPrepStmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/codg_jfspractice_050", "root", "Sadaf@2003");
			
			String sqlQuery = "INSERT INTO Details VALUES(?,?,?,?,?,?)";
			dbPrepStmt =dbConn.prepareStatement(sqlQuery);
			
			dbPrepStmt.setInt(1, id);
			dbPrepStmt.setString(2, firstName);
			dbPrepStmt.setString(3, lastName);
			dbPrepStmt.setString(4, dateOfJoining);
			dbPrepStmt.setString(5, emailAddress);
			dbPrepStmt.setString(6, Password);
			int numOfRowsAffected = dbPrepStmt.executeUpdate();
			if(numOfRowsAffected != 0) {
				out.println("<h2>");
				out.println("<font color='green'>");
				out.println("Congratulations! Sign Up Successful.");
				out.println("</font>");
				out.println("</h2>");
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			out.println("<h2>");
			out.println("<font color='red'>");
			out.println("Apologies! Sign Up Unsuccessful. Please Try Again After Sometime.");
			out.println("</font>");
			out.println("</h2>");
			
			sqlEx.printStackTrace();
		} finally {
			try {
				if (dbPrepStmt != null) {
					dbPrepStmt.close();
				}
				
				if (dbConn != null) {
					dbConn.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
	}
}