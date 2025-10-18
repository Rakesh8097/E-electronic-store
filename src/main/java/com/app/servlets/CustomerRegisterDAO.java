package com.app.servlets;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerRegisterDAO 
{
	public int insertData(UserBean ub)
	{
		int rowCount = 0;
		
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pstmt = con.prepareStatement("insert into customer5 values(?,?,?,?,?,?,?)");
			pstmt.setString(1, ub.getUname());
			pstmt.setString(2, ub.getUpwd());
			pstmt.setString(3, ub.getUfname());
			pstmt.setString(4, ub.getUlname());
			pstmt.setString(5, ub.getUaddr());
			pstmt.setString(6, ub.getUmail());
			pstmt.setString(7, ub.getUmob());
			
			rowCount = pstmt.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return rowCount;
	}
}
