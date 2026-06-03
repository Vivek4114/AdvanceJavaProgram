package com.nit.lab;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;

import java.time.LocalDate; 
import java.time.LocalTime;
import java.time.LocalDateTime;
//import java.sql.TimeStamp;

public class Servlet_Day1_Task1 implements Servlet
{
	private ServletConfig conf;
	public void init(ServletConfig conf) throws ServletException
	 {
		this.conf = conf;
		 System.out.println("init method is Executed");
	 }
	
	public void service(ServletRequest req, ServletResponse res) throws IOException, ServletException{
		LocalTime t =  LocalTime.now();
		PrintWriter out = res.getWriter();
		out.println("Time is " + t);
		
		LocalDate d =  LocalDate.now();
		out.println("Ti is " + d);
		
		LocalDateTime dt = LocalDateTime.now();
		out.println("Local Date Time is " + dt);
		
		System.out.println("service () method is Excepucuted");
				
	}
		
	public void destroy(){
		System.out.println("Destroy Method is Executed");
	}

	public ServletConfig getServletConfig() {
        return conf;
    }
	
	public String getServletInfo(){
	return "ServletInfo is Excecuted ";
	}

}

