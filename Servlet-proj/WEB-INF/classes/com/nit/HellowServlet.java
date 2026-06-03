package com.nit;

import java.io.IOException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;

import java.io.PrintWriter;
 
public class HellowServlet implements Servlet {
	
	private ServletConfig conf;
	
	public void init(ServletConfig conf) throws ServletException{
		this.conf = conf;
		System.out.println("init(SC) is executed");
    }
	
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("Servlet is Excecuted");
		PrintWriter out = res.getWriter();
		out.println( " Service Program is Executed is ");
	}
	public void destroy(){
		System.out.println("destory() is executed");
	}
	
	public ServletConfig getServletConfig(){		
    System.out.println("getServletConfig() is executed");
    return conf;    
}

	
	public String getServletInfo(){
		System.out.println("getServletInfo() is executed");
		return "Hello Servlet";
	}
 
}

