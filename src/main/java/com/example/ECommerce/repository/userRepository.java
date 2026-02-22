package com.example.ECommerce.repository;

import com.example.ECommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userRepository extends JpaRepository<User, Integer> {
    User findByusername(String username);
}
