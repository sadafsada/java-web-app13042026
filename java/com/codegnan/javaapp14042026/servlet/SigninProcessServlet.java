package com.codegnan.javaapp14042026.servlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signin")
//@WebServlet(value = "/signin", loadOnStartup = 2)
public class SigninProcessServlet extends HttpServlet  {
	public SigninProcessServlet() {
		System.out.println("SigninProcessServlet()");
	}
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("SigninProcessServlet: service()");
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		String emailAddress = req.getParameter("emadd");
		String loginPassword = req.getParameter("lpass");
		
		Connection dbConn = null;
		PreparedStatement dbPrepStmt = null;
		ResultSet dbRs = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/codg_jfspractice_050", "root", "Sadaf@2003");
			
			String sqlQuery = "SELECT firstName, lastName FROM Details WHERE email_address=? AND login_password=?";
			dbPrepStmt =dbConn.prepareStatement(sqlQuery);
			
			dbPrepStmt.setString(1, emailAddress);
			dbPrepStmt.setString(2, loginPassword);
			dbRs = dbPrepStmt.executeQuery();
			if(dbRs.next()) {
				out.println("<h2>");
				out.println("<font color='green'>");
				out.println("Welcome " + dbRs.getString(1) + " " + dbRs.getString(2));
				out.println("</font>");
				out.println("</h2>");
			} else {
				out.println("<h2>");
				out.println("<font color='red'>");
				out.println("Invalid Access.");
				out.println("</font>");
				out.println("</h2>");
				out.println("<a href='signin-form.html'>Try Again</a>");
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (dbRs != null) {
					dbRs.close();
				}
				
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