 package com.nit.myServlet;
 import java.io.IOException;
 import java.io.PrintWriter;
 
 import jakarta.servlet.http.HttpServlet;
 import jakarta.servlet.http.HttpServletResponse;
 import jakarta.servlet.http.HttpServletRequest;
 import jakarta.servlet.ServletException;
 import jakarta.servlet.ServletContext;
 import jakarta.servlet.ServletConfig;
 
 import java.sql.Connection; 
 import java.sql.DriverManager;
 import java.sql.ResultSet;
 import java.sql.ResultSetMetaData;
 import java.sql.Statement;
 import java.sql.SQLException;
 
 public class PrintData extends HttpServlet
 {
	@Override 
	 protected void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
		ServletConfig cfg = this.getServletConfig();
		ServletContext ctxt  = this.getServletContext();
		System.out.println("Override Service Method is Executed");
		res.setContentType("text/html");
		PrintWriter o = res.getWriter();
		
		
		String url = ctxt.getInitParameter("url");
		String driver = ctxt.getInitParameter("driver");
		String username = ctxt.getInitParameter("username");
		String password = ctxt.getInitParameter("password");
		
		try{
			
			Class.forName(driver);
			
			Connection con = DriverManager.getConnection(url, username, password);
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from student");
			ResultSetMetaData rsmd = rs.getMetaData();
			int columnCount = rsmd.getColumnCount();
			o.println("I Am Fetching Table from Database and Print Them in Browser");
			o.println("<html>");
			o.println("<head>");
			o.println("<title> Student Table Printing </title>");
			o.println("</head>");
			o.println("<body>");
			o.println("<table border='1' cellspacing='0' width='400px'>");
			o.println("<tr>");
			//Getting Meta Data of Table 
				for(int i = 1; i<=columnCount; i++){
					o.printf("<th> %s </th>", rsmd.getColumnName(i));			
				}
			o.println("</tr>");
			//getting Table Data of Table
			while(rs.next()){
				o.println("<tr>");
					for(int i = 1; i<=columnCount; i++){				
					o.printf("<td>%s </td>", rs.getString(i));

					}
				o.println("</tr>");
				o.println();
				
			}
			o.println("</table>");
			o.println("</body>");
			o.println("</html>");
			
			
		}catch( Exception  e){ 
			 e.printStackTrace() ;
		}
	 }
 }
 