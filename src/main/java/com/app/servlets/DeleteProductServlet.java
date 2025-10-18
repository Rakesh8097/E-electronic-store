package com.app.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet 
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		HttpSession session = req.getSession(false);
		if(session==null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else
		{
			String pcode = req.getParameter("pcode");
			DeleteProductDAO obj = new DeleteProductDAO();
		    int rowCount = obj.deleteData(pcode);
		    if(rowCount>0)
			{
				req.setAttribute("msg", "Product Deleted Successfully");
				req.getRequestDispatcher("view1").forward(req, resp);
				//resp.sendRedirect("ViewProduct.jsp?status=deleted");
			}
			else
			{
				req.setAttribute("msg", "Product Not Deleted");
				req.getRequestDispatcher("DeleteProduct.jsp").forward(req, resp);
			}
		}
	}
}
