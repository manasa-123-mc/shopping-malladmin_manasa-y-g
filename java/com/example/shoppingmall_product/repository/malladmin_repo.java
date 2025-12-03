package com.example.shoppingmall_product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.shoppingmall_product.entity.malladmin;

@Repository
public interface malladmin_repo extends JpaRepository<malladmin , Long>{

}
