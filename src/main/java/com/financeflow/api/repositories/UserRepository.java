package com.financeflow.api.repositories;

import com.financeflow.api.models.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

///  act as Service/ Data Provider
public interface UserRepository extends JpaRepository<User, UUID> {
    User findUserByEmail(String email);
}
