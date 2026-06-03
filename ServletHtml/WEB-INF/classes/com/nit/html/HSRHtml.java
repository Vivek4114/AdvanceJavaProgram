package com.nit.html;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpServletConfig;
import jakarta.servlet.ServletException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.SQLException;


public class HSRHtml extends HttpServlet
{
	/*
	private httpServletConfig config;
	public HttpServletConfig init(HttpServletConfig config) throws ServletException, IOException {
		this.config = config;
	}
	
	protected void service(HttpServletRequest hreq, HttpServletResponce hres) throws ServletException, IOException{
		
	}
	
	public void doPost(HttpServletRequest hreq, HttpServletResponce hres ) throws ServletException, IOException{
	 	
	}
	
	*/
	
	
	public void doGet(HttpServletRequest hreq, HttpServletResponse hres ) throws ServletException, IOException{
		int sno = Integer.parseInt(hreq.getParameter("sno"));
		String sname = hreq.getParameter("sname");
		String cname = hreq.getParameter("cname");
		Double fee = Double.parseDouble(hreq.getParameter("fee"));
		
		try{
			//create connection Object 
		Connection con = DriverManager.getConnection("jdbc:orcle:thin:@localhost:1521:orcl", "c##vivek", "vivek");
		PreparedStatement pstmt = con.prepareStatement("INSERT INTO student22 values(?,?,?,?");
		pstmt.setInt(1,sno);
		pstmt.setString(2,sname);
		pstmt.setString(3,cname);
		pstmt.setDouble(4,fee);	
		pstmt.execute();
		
		PrintWriter out  = hres.getWriter();
		out.println("Recored Is Inserted");
			
			
		}catch(Exception e){
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		
		
	 
	}
}
