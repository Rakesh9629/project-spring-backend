package com.example.project.Service;


import java.util.*;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class StudentService {
//	"http://en.wikipedia.org/w/api.php?action=query&format=json&list=search&srsearch=apple";
	public static final String Base_url="https://en.wikipedia.org/w/api.php";
	public Map<String,Object> getdata(String keyword) {
		RestTemplate rest=new RestTemplate();
		String Url=Base_url+"?action=query&format=json&list=search&srsearch="+keyword;
		Map<String,Object> response=rest.getForObject(Url, Map.class);
		return response;
	}
}
