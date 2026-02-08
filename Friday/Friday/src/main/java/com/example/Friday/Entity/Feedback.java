package com.example.Friday.Entity; // ✅ Ensure correct package structure

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "feedback")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ✅ Corrected annotation
    private Long id;

    private String username;
    private String comment;
    private int rating;

    public Feedback() {}

    public Feedback(String username, String comment, int rating) {
        this.username = username;
        this.comment = comment;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { 
    	this.username = username; 
    }

	public Object getComment1() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setComment(Object comment2) {
		// TODO Auto-generated method stub
		
	}

	public Object getRating1() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setRating(Object rating2) {
		// TODO Auto-generated method stub
		
	}

	public String getComment() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getRating() {
		// TODO Auto-generated method stub
		return null;
	}
    }
 
