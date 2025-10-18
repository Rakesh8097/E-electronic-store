package com.app.servlets;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteProductDAO 
{
	public int deleteData(String pcode)
	{
		int rowCount=0;
		
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pstmt = con.prepareStatement("delete from product5 where PCODE=?");
			pstmt.setString(1, pcode);
			rowCount = pstmt.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		} 
		return rowCount;
	}
}
