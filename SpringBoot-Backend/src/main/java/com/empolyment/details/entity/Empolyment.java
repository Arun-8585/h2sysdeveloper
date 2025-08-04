package com.empolyment.details.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "empolyment")
public class Empolyment {
	
	
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO )
	private long id;
	private String empolymentName;
	private String empolymentEmail;
	private String empolymentDept;
	private double empolymentSalary;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getEmpolymentName() {
		return empolymentName;
	}
	public void setEmpolymentName(String empolymentName) {
		this.empolymentName = empolymentName;
	}
	public String getEmpolymentEmail() {
		return empolymentEmail;
	}
	public void setEmpolymentEmail(String empolymentEmail) {
		this.empolymentEmail = empolymentEmail;
	}
	public String getEmpolymentDept() {
		return empolymentDept;
	}
	public void setEmpolymentDept(String empolymentDept) {
		this.empolymentDept = empolymentDept;
	}
	public double getEmpolymentSalary() {
		return empolymentSalary;
	}
	public void setEmpolymentSalary(double empolymentSalary) {
		this.empolymentSalary = empolymentSalary;
	}
	public Empolyment(long id, String empolymentName, String empolymentEmail, String empolymentDept,
			double empolymentSalary) {
		super();
		this.id = id;
		this.empolymentName = empolymentName;
		this.empolymentEmail = empolymentEmail;
		this.empolymentDept = empolymentDept;
		this.empolymentSalary = empolymentSalary;
	}
	public Empolyment() {
		super();
		
	}
	@Override
	public String toString() {
		return "Empolyment [id=" + id + ", empolymentName=" + empolymentName + ", empolymentEmail=" + empolymentEmail
				+ ", empolymentDept=" + empolymentDept + ", empolymentSalary=" + empolymentSalary + "]";
	}
	public void setEmpolymentSalary(Object object) {
		// TODO Auto-generated method stub
		
	}

}
