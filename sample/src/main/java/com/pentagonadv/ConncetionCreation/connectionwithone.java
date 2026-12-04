package com.pentagonadv.ConncetionCreation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectionwithone {
	private static String url="jdbc:postgresql://localhost:5432/shop?user=postgres&pass=root";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection c=DriverManager.getConnection(url);
			System.out.println(c);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
