package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;
public interface registrationservice {
	// single data sending
  public String registration(registration r);
//multiple data sending
  public String registrations(List<registration> res);
  //delete
  public String deletebyid(Integer id);
  public String deletebyemail(String email);
  public String deletebymobilenumber(Long mobilenumber);
  public String deletebyusername(String username);
  //fetching
  public Optional<registration> registrationdatabyid(Integer id);
  public registration registrationdatabyemail(String email);
  public registration registrationdatabyusername(String username);
  public registration registrationdatabymobilenumber(Long mobilenumber);
  
  public List<registration>getalldetails();
  
}