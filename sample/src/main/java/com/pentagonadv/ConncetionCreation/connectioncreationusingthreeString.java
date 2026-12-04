package com.pentagonadv.ConncetionCreation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectioncreationusingthreeString {
	private static String url="jdbc:postgresql://localhost:5432/shop";
	private static String usr="postgres";
	private static String pass="root";
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection c=DriverManager.getConnection(url,usr,pass);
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
