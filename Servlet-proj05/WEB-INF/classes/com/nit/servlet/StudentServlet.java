 package com.nit.servlet;
 import java.io.IOException;
 import java.io.PrintWriter;
 
 import jakarta.servlet.http.HttpServlet;
 import jakarta.servlet.http.HttpServletRequest;
 import jakarta.servlet.http.HttpServletResponse;
 
 import jakarta.servlet.ServletConfig;
 import jakarta.servlet.ServletContext;
 import jakarta.servlet.ServletException;
	
public class StudentServlet extends HttpServlet
{
	 
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		// we can access the Servlet Config and Contest Object 
		ServletContext ctxt = this.getServletContext();
		ServletConfig cfg = this.getServletConfig();
		
		// 
		String institute = ctxt.getInitParameter("institute");
		String address = ctxt.getInitParameter("address");
		
		
		String sno = cfg.getInitParameter("sno");
		String sname = cfg.getInitParameter("sname");
		String fno = cfg.getInitParameter("fno");
		String fname = cfg.getInitParameter("fname");
	 	res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		out.println("Hellow i am Printing the Table in The Brower..!");
		out.println("<Html>");
		out.println("<head>");
		out.println("<title> Context and Config Object </title>");
			
		out.println("</head>");
		
		 
		out.println("<table border='1'  cellspacing='0' width='400px'>");
			out.println("<caption><h4 style='color:blue'>ServletContext Params values</h4></caption>");
			out.println("  <tr>");
			out.printf(" <th> Institute</th> <td>%s</td>\n",institute);
			out.println("<tr>");
			
			out.println("<tr>");
			out.printf("<th> Address </th> <td> %s </td>\n", address);
			out.println("</tr>");
		out.println("</table>");
		
		
		out.println("<table border='1'  cellspacing='0' width='400px'>");
			out.println("<caption><h4 style='color:red'>ServletContext Params values</h4></caption>");
			out.println("  <tr>");
			out.printf(" <th> Sno</th> <td>%s</td>\n",sno);
			out.println("</tr>");
			
			out.println("<tr>");
			out.printf("<th> sname </th> <td> %s </td>\n", sname);
			out.println("</tr>");
			
			out.println("  <tr>");
			out.printf(" <th> fno</th> <td>%s</td>\n",fno);
			out.println("</tr>");
			
			out.println("<tr>");
			out.printf("<th> fname </th> <td> %s </td>\n", fname);
			out.println("</tr>");
		out.println("</table>");
		out.println("</body>");
		out.println("</Html>");
	 	
	}
}