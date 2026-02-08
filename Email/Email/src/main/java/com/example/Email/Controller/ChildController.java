package com.example.Email.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Email.Entity.ChildEntity;
import com.example.Email.Service.ChildService;

@RestController
public class ChildController {
       @Autowired ChildService child;
       
       @PostMapping("/child")
       public ChildEntity childpost(@RequestBody ChildEntity child1) {
       return child.postchild(child1);
       }
}

//openweathermap.api.url=https://api.openweathermap.org/data/2.5/weather
//openweathermap.api.key=088e3dcfb6cc923b274c2834449c6344
//
//aviationstack.api.url=https://api.aviationstack.com/v1/flights
//aviationstack.api.key=a79682c0409c93a3f525f1920d4d6e54
//
//aviationstack.api.url=https://api.aviationstack.com/v1/flights
//aviationstack.api.key=a79682c0409c93a3f525f1920d4d6e54&iata=PEK
//
//https://api.aviationstack.com/v1/flights?access_key=a79682c0409c93a3f525f1920d4d6e54&iata=PEK
//
//
//
//http://localhost:8080/weather?city=chennai
//http://localhost:8080/flights?iata=PEK
//http://localhost:8080/flights?flightNumber=AA100