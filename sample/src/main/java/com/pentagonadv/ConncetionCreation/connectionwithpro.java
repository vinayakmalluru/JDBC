package com.pentagonadv.ConncetionCreation;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class connectionwithpro {
	public static void main(String[] args) throws IOException {
		try {
			Class.forName("org.postgresql.Driver");
			FileInputStream fls= new FileInputStream("db.properties");
			Properties p=new Properties();
			p.load(fls);
			String url=p.getProperty("url");
			Connection c=DriverManager.getConnection(url,p);
			System.out.println(c);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
