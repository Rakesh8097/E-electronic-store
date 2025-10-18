<%@page import="com.app.servlets.AdminBean"%>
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
         AdminBean bean = (AdminBean)session.getAttribute("abean");
         String msg = (String)request.getAttribute("msg");
         out.println(bean.getA_fname()+" "+msg+"<br><br>");
       %>
       <a href="Addproduct.html">Add Product</a><br><br>
       <a href="view1">View Product</a><br><br>
       <a href="logout">Logout</a><br><br>
    </h1>
</body>
</html>