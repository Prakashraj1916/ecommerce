package com.example.repository;

import com.example.entity.Product;
import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findBycategory(String string);
    List<Product> findBySeller(String string);
    List<Product> findByProductName(String string);

}
