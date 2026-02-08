package com.example.Model.Entity;

import jakarta.persistence.Column; 
import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id; 
import jakarta.persistence.Table; 
import lombok.Data; 
@Entity 
@Table(name="donordetails") 
@Data 
public class DonorEntity { 
 @Id 
 @Column(name="id") 
 @GeneratedValue(strategy = GenerationType.IDENTITY) 
 private int id; 
 @Column(name="name") 
 private String name; 
 @Column(name="email") 
 private String email; 
 @Column(name="number") 
 private long number; 
 @Column(name="address") 
 private String address; 
 @Column(name="bloodgroup") 
 private String bloodgroup; 
}