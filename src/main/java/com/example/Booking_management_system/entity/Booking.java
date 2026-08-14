package com.example.Booking_management_system.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank(message = "Name cannot be blank")
	private String name;
	
	@Email(message = "Invalid email format")
	private String email;
	
	@Pattern(regexp = "^[6-9]\\d{9}$",message = "Invalid mobile number")
	private String mobileNo;
	
	@NotBlank(message = "source cannot be blank")
	private String source;
	
	@NotBlank(message = "Destination cannot be blank")
	private String destination;
	
	@FutureOrPresent(message = "Date and time must be curent or future")
	private LocalDateTime dateAndTime;
	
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public LocalDateTime getDateAndTime() {
		return dateAndTime;
	}
	public void setDateAndTime(LocalDateTime dateAndTime) {
		this.dateAndTime = dateAndTime;
	}
	
	@Override
	public String toString() {
		return "Booking [id=" + id + ", name=" + name + ", email=" + email + ", mobileNo=" + mobileNo + ", source="
				+ source + ", destination=" + destination + ", dateAndTime=" + dateAndTime + "]";
	}
	
	
}