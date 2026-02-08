package com.example.Email;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmailApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailApplication.class, args);
		connection();
	}
	public static void connection(){
		String url="jdbc:mysql://localhost:3306/Email";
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
//openweathermap.api.url=https://api.openweathermap.org/data/2.5/weather
//openweathermap.api.key=088e3dcfb6cc923b274c2834449c6344

//http://localhost:8080/swagger-ui/index.html#/email-controller/getdata
//http://localhost:8080/swagger-ui/index.html
//https://api.aviationstack.com/v1/flights?access_key=a79682c0409c93a3f525f1920d4d6e54&iata=PEK
