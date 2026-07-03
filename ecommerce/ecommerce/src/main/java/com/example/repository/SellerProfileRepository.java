package com.example.repository;

import com.example.entity.SellerProfile;
import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SellerProfileRepository extends JpaRepository<SellerProfile, Integer> {
    Optional<SellerProfile> findByUser(User user);
}
