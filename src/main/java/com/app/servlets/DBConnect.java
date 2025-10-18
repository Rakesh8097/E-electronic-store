package com.app.servlets;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect
{
	  private DBConnect() {}
		
		private static Connection con =null;
		
		static
		{
			try {
				Class.forName(DbInfo.DRIVER);
				con = DriverManager.getConnection(DbInfo.URL, DbInfo.USN, DbInfo.PWD);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
		public static Connection getCon()
		{
			return con;	
		} 
}
