package com.example.Model.Service;

import java.util.*; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;

import com.example.Model.Entity.DonorEntity;
import com.example.Model.Repo.DonorRepo; 
@Service 

public class DonorService {

 @Autowired DonorRepo repo; 
  
 public List<DonorEntity> get_donor() { 
  return repo.findAll(); 
 } 
 public DonorEntity donorsave(DonorEntity donor) { 
  return repo.save(donor); 
 } 
 public String deleteId(int id) { 
  if(repo.existsById(id)) { 
   repo.deleteById(id); 
   return "Value Deleted Successfully"; 
  } else { 
   return "Doesn't exits "+id; 
  } 
 } 
 public DonorEntity updateData(int id, DonorEntity dbe) { 
  if(repo.existsById(id)) { 
   DonorEntity obj = repo.findById(id).get(); 
   obj.setName(dbe.getName()); 
   obj.setAddress(dbe.getAddress()); 
   obj.setBloodgroup(dbe.getBloodgroup()); 
   obj.setEmail(dbe.getEmail()); 
   obj.setNumber(dbe.getNumber()); 
   return repo.save(obj); 
  } 
  return dbe; 
 } 
}