<%@ page import="java.util.Iterator" %>
<%@ page import="com.app.servlets.ProductBean" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.app.servlets.AdminBean" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Products</title>
</head>
<body><center>
   <h1>
   <% 
      // Display success or error message if available
      String msg = (String) request.getAttribute("msg");
      if (msg != null) {
   %>
        <p style="color:green;"><%= msg %></p>
   <%
      }
   %>

   <%
     AdminBean bean = (AdminBean)session.getAttribute("abean");
     ArrayList<ProductBean> al = (ArrayList<ProductBean>)session.getAttribute("productlist");

     out.println("<u>Hello "+bean.getA_fname()+", these are your product details:</u><br><br>");
     
     if(al == null || al.size() == 0)
     {
    	 out.println("Products are not available");
     }
     else
     {
    	 Iterator<ProductBean> i = al.iterator();
    	 while(i.hasNext())
    	 {
    		 ProductBean pb = i.next();
    		 out.println(pb.getpCode()+" "+pb.getpName()+" "+pb.getpComp()+" "+pb.getpPrice()+" "+pb.getpQty()
    		                           +" <a href='edit?pcode="+pb.getpCode()+"'>Edit</a>"
    		                           +" <a href='delete?pcode="+pb.getpCode()+"'>Delete</a>"+"<br><br>");
    	 }
     }

   %>
   </h1>
</body>
</html>
