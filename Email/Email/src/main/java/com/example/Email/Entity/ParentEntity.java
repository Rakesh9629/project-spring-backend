package com.example.Email.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Parent")
@Data
@NoArgsConstructor
public class ParentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="stu_id")
	private int stu_id;
	@Column(name="stu_name")
	private String stu_name;
	@Column(name="stu_class")
	private String stu_class;
	@JoinColumn(name="address_id")
	@OneToOne(cascade=CascadeType.ALL)//CASCADE - TO HANDLE THE OPERATION
	private ChildEntity child;
}

