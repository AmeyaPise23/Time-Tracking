package com.example.demo.dto;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.*;

public class UserReqestDto {
	
    private int id;
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank
    @Size(max = 100, message = "Username cannot exceed 100 characters")
    @Pattern(
        regexp = "^[a-zA-Z0-9_]{4,100}$",
        message = "Invalid username format"
    )
    private String username;
    
    private String password;
    
    @Email(message = "Invalid email format")
    private String email;
    
    @NotBlank(message = "User type is required")
    private int user_type;
    
    @Pattern(regexp = "^[0-9]{10}$", message = "Contact must be 10 digits")
    private String contactNo;
    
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getUser_type() {
		return user_type;
	}
	public void setUser_type(int user_type) {
		this.user_type = user_type;
	}
	public String getContactNo() {
		return contactNo;
	}
	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}
    
}
