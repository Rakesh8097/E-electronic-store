package com.app.servlets;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO 
{
	public UserBean selectData(String uname,String upwd)
	{
		UserBean bean = null;
		
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pstmt = con.prepareStatement("select * from customer5 where UNAME=? and PWORD=?");
			pstmt.setString(1, uname);
			pstmt.setString(2, upwd);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				bean = new UserBean();
	
				bean.setUname(rs.getString(1));
				bean.setUpwd(rs.getString(2));
				bean.setUfname(rs.getString(3));
				bean.setUlname(rs.getString(4));
				bean.setUaddr(rs.getString(5));
				bean.setUmail(rs.getString(6));
				bean.setUmob(rs.getString(7));
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return bean;
	}
}
