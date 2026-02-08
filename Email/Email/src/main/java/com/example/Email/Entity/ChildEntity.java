package com.example.Email.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
@Table(name="child")
@Data
@NoArgsConstructor
public class ChildEntity {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	@Column(name="address_id")
	private int address_id;
	@Column(name="address")
	private String address;
	@JoinColumn(name="stu_id")
	@OneToOne(cascade=CascadeType.ALL)//CASCADE - TO HANDLE THE OPERATION
	@JsonBackReference
	private ParentEntity parent;

}
