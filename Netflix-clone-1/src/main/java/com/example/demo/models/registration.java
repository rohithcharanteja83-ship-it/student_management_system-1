package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
public class registration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Size(min=4,max=35)
	private String firstname;
	@Size(min=4,max=35)
	private String lastname;
	@Size(min=4,max=35)
	private String username;
//	@Pattern(regexp = "")
	@Size(min=6,max=15)
	private String password;
	private Boolean gender;
	@Min(10)
	@Max(12)
	private Long mobilenumber;
	@Email
	private String email;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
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
	public Boolean getGender() {
		return gender;
	}
	public void setGender(Boolean gender) {
		this.gender = gender;
	}
	public Long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(Long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public registration(Integer id, @Size(min = 4, max = 35) String firstname, @Size(min = 4, max = 35) String lastname,
			@Size(min = 4, max = 35) String username, @Size(min = 6, max = 15) String password, Boolean gender,
			@Min(10) @Max(12) Long mobilenumber, @Email String email) {
		super();
		this.id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.username = username;
		this.password = password;
		this.gender = gender;
		this.mobilenumber = mobilenumber;
		this.email = email;
	}
	public registration() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}