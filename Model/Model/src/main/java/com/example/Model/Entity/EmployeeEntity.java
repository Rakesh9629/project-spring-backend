package com.example.Model.Entity;

import jakarta.persistence.*; 
import lombok.*; 
 
@Entity 
@Table(name = "employees") 
@Data 
@NoArgsConstructor 
@AllArgsConstructor
public class EmployeeEntity {
 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id; 
     
    private String name; 
    private String designation; 
    private double salary; 
    

    
}

