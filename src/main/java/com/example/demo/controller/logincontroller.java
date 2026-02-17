package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.login;
import com.example.demo.service.loginservice;

@RestController
@RequestMapping("api/v1")
public class logincontroller {
@Autowired
loginservice service;
@PostMapping("/login")
public String adduser(@RequestBody login l){
	return service.adduser(l);
}
@PutMapping("/loginupdate/{email}")
public String updateuser(@RequestBody login l, String email) {
	return service.updateuser(l, email);
}
@DeleteMapping("/login/{email}")
public String deleteuser(@PathVariable  String email) {
	return service.deleteuser(email);
}
@GetMapping("/logindatas")
public List<login> getalluser(){
	return service.getalluser();
}
@GetMapping("/logindata/{email}")
public login loginuser(@PathVariable String email) {
	return service.loginuser(email);
}
@PostMapping("/logins")
public List<login> adddatas(@RequestBody List<login >l){
	return service.adddatas(l);
 	
}
}
