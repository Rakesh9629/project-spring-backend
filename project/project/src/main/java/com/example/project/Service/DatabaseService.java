package com.example.project.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.project.Entity.DatabaseEntity;
import com.example.project.Repo.DatabaseRepo;


@Service
public class DatabaseService {
	@Autowired  DatabaseRepo Repo;
	
	public List<DatabaseEntity> hello() {
		return Repo.findAll();
	}
	public DatabaseEntity usersave(DatabaseEntity user) {
		return Repo.save(user);
	}



public String deleteid(int id) {
	if(Repo.existsById(id)) {
		Repo.deleteById(id);
		return "Value Deleted Sucessfully";
	}
	else {
		return "Not Found"+id;
	}
}
 public  DatabaseEntity updateids(int id ,DatabaseEntity etd) {
	 if(Repo.existsById(id)) {
		 DatabaseEntity obj=Repo.findById(id).get();
		 obj.setName(etd.getName());
		 obj.setAmount(etd.getAmount());
		 return Repo.save(obj);
	 }
	return etd;
	 
 }
public Page<DatabaseEntity> get_all_data(int page,int size) {
	PageRequest  obj=PageRequest.of(page, size);
	return Repo.findAll(obj);
}

// public List<DatabaseEntity> get_and(String name,long amount){
//	  return Repo.findByNameAndAmount(name,amount);
//  
//
//   }
 public List<DatabaseEntity> in_operation(List<String> name) {
	 return Repo.findByNameIn(name);
 }
 
 public List<DatabaseEntity> prefix(String name)
	{
		return Repo.findByNameStartingWith(name);
	}

public List<DatabaseEntity> findalldata(){
	return Repo.rakesh();
	
}
public List<DatabaseEntity> findByid(int id){
	return Repo.narain(id);
}
public String deleteByid(int id){
	Repo.nish(id);
	return id + " Deleted";
}
}
