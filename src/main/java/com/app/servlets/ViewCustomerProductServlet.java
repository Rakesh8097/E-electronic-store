package com.app.servlets;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/view2")
public class ViewCustomerProductServlet extends HttpServlet 
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		HttpSession session = req.getSession();
		
		if(session==null)
		{
			req.getRequestDispatcher("UserLogin.html").forward(req, resp);
		}
		else
		{
			ViewCustomerProductDAO obj = new ViewCustomerProductDAO();
			ArrayList<ProductBean> al = obj.retrieveProduct();
			session.setAttribute("Cproductlist", al);
			req.getRequestDispatcher("CViewproduct.jsp").forward(req, resp);
		}
	}
}
