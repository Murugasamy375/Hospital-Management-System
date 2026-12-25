package com.example.PatientManage.dto;

public class PatientRequestDto {
	private String name;
	private String address;
	private String date;
	private String email;
	private String registeredDate;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRegisteredDate() {
		return registeredDate;
	}
	public void setRegisteredDate(String registeredDate) {
		this.registeredDate = registeredDate;
	}
	public PatientRequestDto(String name, String address, String date, String email, String registeredDate) {
		super();
		this.name = name;
		this.address = address;
		this.date = date;
		this.email = email;
		this.registeredDate = registeredDate;
	}
	
	
}
