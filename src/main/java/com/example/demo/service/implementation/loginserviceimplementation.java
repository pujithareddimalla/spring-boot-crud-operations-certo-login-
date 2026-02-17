package com.example.demo.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.login;
import com.example.demo.repository.loginrepository;
import com.example.demo.service.loginservice;

import jakarta.transaction.Transactional;
@Service
public class loginserviceimplementation implements loginservice {
	@Autowired
	loginrepository repo;
	

	@Override
	public String adduser(login l) {
		// TODO Auto-generated method stub
		repo.save(l);
		return "successfully added";
	}

	@Override
	public String updateuser(login l, String email) {
		login l1=repo.findByEmail(email);
		l1.setEmail(l.getEmail());
		l1.setPassword(l.getPassword());
		l1.setAddress(l.getAddress());
		repo.save(l1);
		return "succesfully updated";
	}
    @Transactional
	@Override
	public String deleteuser(String email) {
		// TODO Auto-generated method stub
		repo.deleteByEmail(email);
		return "successsfully deleted"+email;
	}

	@Override
	public List<login> getalluser() {
		// TODO Auto-generated method stub
		return (List<login>) repo.findAll();
	}

	@Override
	public login loginuser(String email) {
		// TODO Auto-generated method stub
		return repo.findByEmail(email);
	}
	
	@Override
	public List<login> adddatas(List<login> l){
	return (List<login>) repo.saveAll(l);
	}

}