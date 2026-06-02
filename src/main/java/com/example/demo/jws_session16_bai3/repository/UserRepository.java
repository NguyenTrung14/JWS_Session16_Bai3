package com.example.demo.jws_session16_bai3.repository;

import com.example.demo.jws_session16_bai3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
