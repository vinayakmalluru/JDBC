package com.pentagonadv.LoadingOrRegistering;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;
public class RegisteringOfDriver {
	public static void main(String[] args) {
		Driver d=new Driver();
		try {
			DriverManager.registerDriver(d);
			System.out.println("registering done");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
   
}
