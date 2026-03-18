package com.code.products_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.code.products_backend.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
