package com.example.demo;
//
//import org.springframework.stereotype.Service;
//import java.util.*;
//@Service
//public class StudentService {
//	 public List<StudenEntity> getDetails(){
//		  return  Arrays.asList(new StudenEntity(1,"anand",9629979),
//		  new StudenEntity(2,"nara",9629979),
//		  new StudenEntity(3,"melvin",9629979),
//		  new StudenEntity(4,"sabari",9629979));
//		  
//  }
//}

import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StudentService{
	@Value("${weather.api}")
	private String weather;
	public static final String Base_url="https://api.openweathermap.org/data/2.5/weather";
//	https://api.openweathermap.org/data/2.5/weather?lat=57&lon=-2.15&appid={API key}&units=metric
	
	
    public StudenEntity getweather(double lat,double lon) {
	RestTemplate rest= new RestTemplate();
	String url=Base_url+"?lat="+ lat+"&lon="+lon+"&appid="+weather+"&units=metric";	
	Map<String,Object> response=rest.getForObject(url,Map.class);
	
	if(response!=null) {
		List<Map<String,String>> des=(List<Map<String,String>>)response.get("weather");
		String description=des.get(0).get("desceription");
		
		
		Map<String,Object> temp=(Map<String,Object>) response.get("main");
		
		double temper=(double) temp.get("temp");
		
		String name=(String) response.get("name");
		 
		return new StudenEntity(name, temper, description);
	}
	return null;
	}
}