package com.nit.servlet;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletConfig;
//import jakarta.servlet.ServletInfo;
import jakarta.servlet.ServletException;

import java.sql.Timestamp;

public class Servlet02 extends GenericServlet{
 
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException{
		long milliSecs = System.currentTimeMillis();
				 
				Timestamp ts = new Timestamp(milliSecs);
				 
		System.out.println("Service Method is Executed");
		PrintWriter out = resp.getWriter();
		out.println("Service Method is Executed And Current Time is  : " + ts);	
	}
 
	
}