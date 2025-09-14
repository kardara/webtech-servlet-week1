package auca.ac.rw;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/display")
public class DisplayNames extends HttpServlet 

{
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException 
	{
		String fName= req.getParameter("fName");
		String lName= req.getParameter("lName");
		
		PrintWriter out=res.getWriter();
		out.print("My names are "+fName+" "+lName);
		
	}
}
