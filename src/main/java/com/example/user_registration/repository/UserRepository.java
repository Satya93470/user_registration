package com.example.user_registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user_registration.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}