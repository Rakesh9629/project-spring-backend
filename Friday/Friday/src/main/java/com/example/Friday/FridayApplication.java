package com.example.Friday;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FridayApplication {

	public static void main(String[] args) {
		SpringApplication.run(FridayApplication.class, args);
		System.out.println("today is friday");
	}
	
	public static void connection(){
		String url="jdbc:mysql://localhost:3306/student";
		String user="root";
		String pass="root";
		
		try(Connection conn = DriverManager.getConnection(url, user, pass)){
		if(conn!=null) {
			System.out.print("Connection Sucessfully");
		}}
		catch(SQLException e) {
			System.out.print("Connection unSucessfully.."+e.getMessage());
		}
		
	}

}

