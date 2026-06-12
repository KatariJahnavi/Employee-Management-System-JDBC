package com.jspiders.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertTheRecord {
	public static void main(String[] args) {
		Connection con=null;
		Statement stmt=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=root");
			stmt=con.createStatement();
			stmt.executeUpdate("insert into btm.student values(1,'manu',88),(5,'ram',85)");
			stmt.executeLargeUpdate("update btm.student set marks=80 where id=3;");
			stmt.executeUpdate("delete from btm.student where id=2");
			System.out.println("record is inserted");
		}
		catch(ClassNotFoundException | SQLException e){
			e.printStackTrace();
			
		}
		finally {
			if(stmt!=null) {
				try {
					stmt.close();
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
