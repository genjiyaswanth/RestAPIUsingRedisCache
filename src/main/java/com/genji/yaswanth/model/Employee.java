package com.genji.yaswanth.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "emp_tab")
public class Employee implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue
	@Column(name = "emp_id_col")
	private Integer empId;
	@Column(name="emp_name_col")
	private String empName;
	@Column(name="emp_gender_col")
	private String empGender;
	@Column(name="emp_address_col")
	private String empAddress;
	

}
