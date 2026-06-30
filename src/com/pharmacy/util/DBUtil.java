package com.pharmacy.util;

import java.sql.*;
public class DBUtil {
public static Connection getDBConnection()
{
	try {
		Class.forName("oracle.jdbc.OracleDriver");
		
		String url="jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String username="pharmacy";
		String pass="pharmacy";
	  return DriverManager.getConnection(url,username,pass);
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
}
}
