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

@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		HttpSession session = req.getSession(false);
		if(session==null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else
		{
			String pcode = req.getParameter("pcode");
			ArrayList<ProductBean> al = (ArrayList<ProductBean>)session.getAttribute("productlist");
			ProductBean pb = null;
			Iterator<ProductBean> i = al.iterator();
			while(i.hasNext())
			{
				pb = i.next();
				if(pcode.equals(pb.getpCode()))
				{
					break;
				}
			}
			pb.setpPrice(req.getParameter("pprice"));
			pb.setpQty(req.getParameter("pqty"));
			
			UpdateProductDAO obj = new UpdateProductDAO();
			int rowCount = obj.updateProduct(pb);
			if(rowCount>0)
			{
				req.setAttribute("msg", "Product updated Successfully");
				req.getRequestDispatcher("UpdateProduct.jsp").forward(req, resp);
			}
			else
			{
				req.setAttribute("msg", "Product Not updated");
				req.getRequestDispatcher("UpdateProduct.jsp").forward(req, resp);
			}
		}
	}
}
