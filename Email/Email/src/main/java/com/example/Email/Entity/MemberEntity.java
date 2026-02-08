package com.example.Email.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Member")
@Data
@NoArgsConstructor
public class MemberEntity {

	@Id      //primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="member_id")
	private int member_id;
	@Column(name="member_name")
	private String member_name;
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(
	        name="entrolledcourse",
	        joinColumns=@JoinColumn(name=" member_id"),
	        inverseJoinColumns = @JoinColumn(name="course_id")
	        )
	private  List<CourseEntity>  course;
	
}