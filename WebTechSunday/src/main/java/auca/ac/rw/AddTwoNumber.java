package auca.ac.rw;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add1")
public class AddTwoNumber extends HttpServlet

{
	public void service (HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException 
	{
		int num1=Integer.parseInt(req.getParameter("num1"));
		int num2=Integer.parseInt(req.getParameter("num2"));
		
		int sum=num1+num2;
		PrintWriter out = res.getWriter();
		
		req.setAttribute("sum", sum);
		RequestDispatcher rd = req.getRequestDispatcher("square");
		rd.forward(req, res);
		
	}

}
