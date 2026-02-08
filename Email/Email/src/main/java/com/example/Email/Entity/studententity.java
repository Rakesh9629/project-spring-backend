package com.example.Email.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
public class studententity {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "studid")
	    private int studid;
	    @Column(name = "studname")
	    private String studname;
//	    @JoinColumn(name = "teacherid")
//	    @OneToMany
//	    private teacherentity teacher;
}

