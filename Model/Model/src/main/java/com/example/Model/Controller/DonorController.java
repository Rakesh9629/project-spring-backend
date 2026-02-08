package com.example.Model.Controller;

import java.util.*; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.DeleteMapping; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.PutMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController;

import com.example.Model.Entity.DonorEntity;
import com.example.Model.Service.DonorService; 
 
@RestController 
public class DonorController {

 @Autowired DonorService std; 
 @GetMapping("/getdonors") 
 public List<DonorEntity> get_donor(){ 
  return std.get_donor(); 
 } 
 @PostMapping("/postdonors") 
     public DonorEntity post_donors(@RequestBody DonorEntity donor) { 
     return std.donorsave(donor); 
    } 
     @DeleteMapping("/deletedonor/{id}") 
    public String delete_donor(@PathVariable int id) { 
     return std.deleteId(id); 
    } 
    @PutMapping("/updatedonor/{id}") 
    public DonorEntity update(@PathVariable int id,@RequestBody 
DonorEntity dbe) { 
     return std.updateData(id, dbe); 
    }
}