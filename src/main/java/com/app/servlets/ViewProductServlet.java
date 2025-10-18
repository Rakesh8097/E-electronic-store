package com.app.servlets;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/view1")
public class ViewProductServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		HttpSession session  = req.getSession(false);
		if(session==null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else
		{
			ViewProductDAO obj = new ViewProductDAO();
			ArrayList<ProductBean> al = obj.retrieveData();
			session.setAttribute("productlist", al);
			
			//up
			String msg = (String) req.getAttribute("msg");
			if (msg != null) 
			{
				req.setAttribute("msg", msg); // carry msg to JSP
			}
			
			req.getRequestDispatcher("ViewProduct.jsp").forward(req, resp);
		}
	}
}
