package com.app.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class CustomerLoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		CustomerLoginDAO obj = new CustomerLoginDAO();
		UserBean ubean = obj.selectData(req.getParameter("uname"), req.getParameter("pwd"));
		
		if(ubean==null)
		{
			req.setAttribute("msg", "Invalid Credentials!!!");
			req.getRequestDispatcher("UserLogin.html").forward(req, resp);
		}
		else
		{
			HttpSession session = req.getSession();
			session.setAttribute("ubean", ubean);
			req.getRequestDispatcher("UserHome.jsp").forward(req, resp);
		}
	}
}
