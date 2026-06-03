package com.nit;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpServletConfig;
import jakarta.servlet.ServletException;

public class MyHttpServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest hreq, HttpServletResponse hres)
	throws ServletException, IOException{
		
		System.out.println("Serive Method is Executed");
		PrintWriter out = hres.getWriter();
		out.println("Override MyHttpServlet Method is Excecuted ");
		
	}
	/*
	@Override
	public void doGet(HttpServletRequest hreq, HttpServletResponse hres)throws ServletException, IOException{
		System.out.println("doGet Method is Executed");
		PrintWriter out = hreq.getWriter();
		out.println("Override MyHttpServlet doGet Method is Excecuted ");
	}


	@Override
	public void doPost(HttpServletRequest hreq, HttpServletResponse hres)throws ServletException, IOException{
		System.out.println("do Post Method is Executed");
		PrintWriter out = hreq.getWriter();
		out.println("Override MyHttpServlet  doPost Method is Excecuted ");
	}
	*/

}
