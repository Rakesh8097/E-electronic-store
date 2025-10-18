package com.app.servlets;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BuyProductDAO 
{
	public int buyProduct(String pcode)
	{
		int rowCount = 0;
		
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pstmt = con.prepareStatement("select * from product5 where");
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return rowCount;
	}
}
