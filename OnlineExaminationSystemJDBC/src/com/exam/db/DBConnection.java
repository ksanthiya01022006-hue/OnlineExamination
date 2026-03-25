package com.exam.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	 public static Connection getConnection() {
	        try {
	            return DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/exam_db",
	                "root",
	                "Sharmi16"
	            );
	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	 }

}
