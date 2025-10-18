<%@page import="com.app.servlets.AdminBean"%>
<%@page import="com.app.servlets.ProductBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body><center>
    <h1>
       <%
         AdminBean abean = (AdminBean)session.getAttribute("abean");
         ProductBean pbean = (ProductBean)request.getAttribute("pbean");
         out.println("Hello "+abean.getA_fname()+" please Edit!!");
       %>
       
       <form action="update" method="post">
          Product Price<input type="text" name="pprice" value="<%= pbean.getpPrice()%>"><br><br>
          Product Quantity<input type="text" name="pqty" value="<%= pbean.getpQty() %>"><br><br>
          <input type="hidden" name="pcode" value="<%= pbean.getpCode()%>">
          <input type="submit" value="Update">
       </form>
    </h1>
</body>
</html>