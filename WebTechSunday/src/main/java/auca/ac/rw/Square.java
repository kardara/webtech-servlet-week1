package auca.ac.rw;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/square")
public class Square extends HttpServlet
{
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException 
	
	{
		PrintWriter out = res.getWriter();
		int sum=(int)(req.getAttribute("sum"));
		sum=sum*sum;
		out.println("The Square of the sum is: "+sum);
	}
}
