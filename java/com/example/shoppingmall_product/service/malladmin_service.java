package com.example.shoppingmall_product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.shoppingmall_product.entity.malladmin;
import com.example.shoppingmall_product.repository.malladmin_repo;


@Service
public class malladmin_service {
	@Autowired
	
	public malladmin_repo sr;
	// create 
	public malladmin registeredpersons(malladmin s) {
	return sr.save(s);

}
//read
	public List<malladmin> getpersons(){
		return(List<malladmin>)sr.findAll();
	}
	//delete
	public void deletepersons(Long id) {
		sr.deleteById(id);
	}

	
}
	
