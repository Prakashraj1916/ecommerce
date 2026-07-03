package com.example.repository;

import com.example.entity.Product;
import com.example.entity.User;
import com.example.entity.WishList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WishListRepository  extends JpaRepository<WishList, Integer> {
    List<WishList> findByUser(User user);
    Optional<WishList> findByUserAndProduct(User user, Product product);


}
