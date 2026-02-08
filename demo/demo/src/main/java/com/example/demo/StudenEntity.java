//
//package com.example.demo;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.fasterxml.jackson.annotation.JsonProperty;
//
//public class StudenEntity {
//private int id;
//@JsonProperty("Full_name")
//private String name;
//@JsonIgnore
//private long mobile;
//
//public StudenEntity(int id, String name, long mobile) {
//	super();
//	this.id = id;
//	this.name = name;
//	this.mobile = mobile;
//}
//public int getId() {
//	return id;
//}
//public void setId(int id) {
//	this.id = id;
//}
//public String getName() {
//	return name;
//}
//public void setName(String name) {
//	this.name = name;
//}
//public long getMobile() {
//	return mobile;
//}
//public void setMobile(long mobile) {
//	this.mobile = mobile;
//}
//}
package com.example.demo;


public class StudenEntity {
private String location;
private double temp;
private String description;
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public double getTem() {
	return temp;
}
public void setTem(double temp) {
	this.temp = temp;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public StudenEntity(String location, double temp, String description) {
	super();
	this.location = location;
	this.temp = temp;
	this.description = description;
}


}
