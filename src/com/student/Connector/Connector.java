package com.student.Connector;

import java.sql.*;

public class Connector { //helper class
	public static Connection requestConnection() throws SQLException ,ClassNotFoundException { //helper method
		Connection con =null;
		String url = "jdbc:mysql://localhost:3306/pentagon";
		String user="root";
		String password ="Akhilesh@2003";
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(url,user,password);
		return con;
	}
}
 