package com.app.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reg")
public class CustomerRegisterServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
        UserBean bean = new UserBean();
		
		bean.setUname(req.getParameter("usname"));
		bean.setUpwd(req.getParameter("uspwd"));
		bean.setUfname(req.getParameter("usfname"));
		bean.setUlname(req.getParameter("uslname"));
		bean.setUaddr(req.getParameter("usadr"));
		bean.setUmail(req.getParameter("usmail"));
		bean.setUmob(req.getParameter("usmob"));
		
		CustomerRegisterDAO obj = new CustomerRegisterDAO();
		int rowCount = obj.insertData(bean);
		
		if(rowCount>0)
		{
			req.setAttribute("msg","User registered Successfully <br><br>");
			req.getRequestDispatcher("CRegister.jsp").forward(req, resp);
		}
		else
		{
			req.setAttribute("msg","Registration Failed <br><br>");
			req.getRequestDispatcher("CRegister.jsp").forward(req, resp);
		}
	}
}
