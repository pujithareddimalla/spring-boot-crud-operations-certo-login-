package com.example.demo.service;

import java.util.List;

import com.example.demo.models.login;

public interface loginservice {
	public String adduser(login l);
	public String updateuser(login l, String email);
	public String deleteuser(String email);
	public List<login>getalluser();
	public login loginuser(String email);
	public List<login>adddatas(List<login> l);
}