package com.example.Email.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "teacher")
@Data
@NoArgsConstructor
public class teacherentity {

	   @Id
	    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	    @Column(name = "teacherid")
	    private int teacherid;
	    @Column(name = "teachername")
	    private String teachername;
	    @Column(name = "subject")
	    private String subject;
	    
	    @OneToMany(cascade=CascadeType.ALL)
	    @JoinColumn(name="teacherid")
	    private List<studententity> students;
	    
	}

