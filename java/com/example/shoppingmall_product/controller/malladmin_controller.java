package com.example.shoppingmall_product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.shoppingmall_product.entity.malladmin;
import com.example.shoppingmall_product.service.malladmin_service;

@RestController
public class malladmin_controller {
	@Autowired
	private malladmin_service ss;
	
	@PostMapping("/add") //save
	
	public malladmin registeredpersons(@RequestBody malladmin s) {
	     return ss. registeredpersons(s);
	

}
@GetMapping("/getpersons") //get
public List<malladmin> getpersons()
{
	return ss.getpersons();
	}
 @DeleteMapping("/deletepersons/{id}")//delete
 public void deletepersons(@PathVariable("id") Long id) {
 ss.deletepersons(id);
 }


}