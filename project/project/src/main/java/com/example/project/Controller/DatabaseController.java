package com.example.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.Entity.DatabaseEntity;
import com.example.project.Service.DatabaseService;

@RestController
public class DatabaseController {
	@Autowired DatabaseService std;
	@GetMapping("/fetch")
	public List<DatabaseEntity> hi()
	{
		return std.findalldata();
	}
	@GetMapping("/fetchid/{id}")
	public List<DatabaseEntity> getid(@PathVariable int id)
	{
		return std.findByid(id);
	}
	@DeleteMapping("/deleteid/{id}")
	public String deleid(@PathVariable int id)
	{
		return std.deleteByid(id);
	}
	
	
	 @GetMapping("/print")
	   public String fun(@RequestParam String name)
	   {
		   return "Hello " + name;
	   }
	   @GetMapping("/path/{name}/{age}")
	   public String hi(@PathVariable String name,@PathVariable int age) 
	   {
		   return "Hello "+ name+" "+ age;
	   }
	   @PostMapping("/save")
	   public String postall(@RequestBody DatabaseEntity obj ) {
		   return "Name : "+ obj.getName()+" Amount: "+obj.getAmount();
	   }
	   @RequestMapping(value="/getall",method=RequestMethod.GET)
	   public String post() {
		  return "hello World";
	   }
	   @PostMapping("/post")
	   public DatabaseEntity postall1(@RequestBody DatabaseEntity user) {
		   return std.usersave(user);
	   }
	   
	   @DeleteMapping("/delete/{id}")
	   public String deleted (@PathVariable int id) {
		   return std.deleteid(id);
	   }
	   
	   @PutMapping("/updated/{id}")
	   public DatabaseEntity updatedone(@PathVariable int id,@RequestBody DatabaseEntity etd) {
		   return std.updateids(id, etd);
	   }
	   
	   @GetMapping("/page")
	   public Page<DatabaseEntity> get_all_dt(@RequestParam int page,@RequestParam int size) {
		   return std.get_all_data(page, size);
	   }
	   
//	   @GetMapping("/and")
//	   public List<DatabaseEntity> get_and(@RequestParam String name,@RequestParam long amount) {
//		   return std.get_and(name, amount);
//		  
		   
//	  }
	   @GetMapping("/in")
	  public List<DatabaseEntity> specific_111(@RequestParam List<String> name) {
		  return std.in_operation(name);
	  }

}






