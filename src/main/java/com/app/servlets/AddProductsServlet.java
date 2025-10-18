package com.app.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/aps")
public class AddProductsServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		HttpSession session = req.getSession();
		if(session==null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else
		{
			ProductBean bean = new ProductBean();
			AddProductDAO obj = new AddProductDAO();
			
			bean.setpCode(req.getParameter("pcode"));
			bean.setpName(req.getParameter("pname"));
			bean.setpComp(req.getParameter("pcom"));
			bean.setpPrice(req.getParameter("price"));
			bean.setpQty(req.getParameter("pqty"));
			
			int rowCount = obj.insertProductDetails(bean);
			
			if(rowCount>0)
			{
				req.setAttribute("msg", "Product details added successfully!!!");
				req.getRequestDispatcher("AddProduct.jsp").forward(req, resp);
			}
			else
			{
				req.setAttribute("msg", "Product details NOT added!!!");
				req.getRequestDispatcher("AddProduct.jsp").forward(req, resp);
			}
		}
	}
}
