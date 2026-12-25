package com.example.demo.service.service_imple;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registrationservice;
@Service
public class registrationserviceimple implements registrationservice {
	final registration_repository repo;

	registrationserviceimple(registration_repository repo) {
		this.repo = repo;
	}

	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "Successfully inserted";
	}

	@Override
	public String registrations (List<com.example.demo.models.registration> res) {
	    repo.saveAll(res);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted "+id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully Deleted ";
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully Deleted";
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Successfully Deleted";
	}

	@Override
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id) {
		
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyemail(String email) {
		
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyusername(String username) {
		
		return repo.findByUsername(username);
	}

	@Override
	public com.example.demo.models.registration registrationdatabymobilenumber(Long mobilenumber) {
		
		return repo.findByMobilenumber(mobilenumber);
	}
	@Override
	public List<registration>getalldetails(){
		return repo.findAll();
	}
	

}