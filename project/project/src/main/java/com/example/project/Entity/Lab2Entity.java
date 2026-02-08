package com.example.project.Entity;

public class Lab2Entity {
	  private int id;
	  private String name;
      private String des;
      
      public Lab2Entity(int id, String name, String des) {
		super();
		this.id = id;
		this.name = name;
		this.des = des;
	}
      
	public Lab2Entity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDes() {
		return des;
	}
	public void setDes(String des) {
		this.des = des;
	}
	
      
}
