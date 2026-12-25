package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.service.registrationservice;

@Controller
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class registrationcontroller {
	final registrationservice service;

	registrationcontroller(registrationservice service) {
		this.service = service;
	}
  


// single data sending
@PostMapping("/registration")
public String registration(@RequestBody registration r) {
	
	return service.registration(r);  
}
// multiple data
@PostMapping("/registrations")
public String registrations(@RequestBody List<registration> res) {
	return service.registrations(res);
}
//delete
@DeleteMapping("/deleteregisterid/{id}")
public String deletebyid(@PathVariable Integer id) {
	return service.deletebyid(id);
}
@DeleteMapping("/deleteregisteremail/{email}")
public String deletebyemail(@PathVariable String email) {
	return service.deletebyemail(email);
}
@DeleteMapping("/deleteregitermobilenumber/{mobilenumber}")
public String deletebymobilenumber(@PathVariable Long mobilenumber) {
	return service.deletebymobilenumber(mobilenumber);
}
@DeleteMapping("/deleteregisterusername/{username}")
public String deletebyusername(@PathVariable String username) {
	return service.deletebyusername(username);
}
//fetching
@GetMapping("/registerid/{id}")
public Optional<registration> registrationdatabyid(@PathVariable Integer id){
	return service.registrationdatabyid(id);
}
@GetMapping("/registeremail/{email}")
public registration registrationdatabyemail(@PathVariable String email) {
	return service.registrationdatabyemail(email);
}
@GetMapping("/registerusername/{username}")
public registration registrationdatabyusername(@PathVariable String username) {
	return service.registrationdatabyusername(username);
}
@GetMapping("/registermobilenumber/{mobilenumber}")
public registration registrationdatabymobilenumber(@PathVariable Long mobilenumber){
	return service.registrationdatabymobilenumber(mobilenumber);
}
@GetMapping("registrationsdata")
public List<registration>getalldetails(){
	return service.getalldetails();
}

}