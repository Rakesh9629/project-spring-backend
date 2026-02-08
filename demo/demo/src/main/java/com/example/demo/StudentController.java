package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class StudentController {
	 @Autowired
	  private StudentService std;
	 
	  @GetMapping("/weather")
	  public StudenEntity process(@RequestParam double lat,@RequestParam double lon) {
		return std.getweather(lat,lat);
	  }

}
