package com.bangvan.userservice.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.bangvan.userservice.model.User;

@Repository
public interface UserRepository extends MongoRepository<User, String>{

    Optional<User> findByUsername(String username);

    Optional<User> findByUserId(String userId);
    
}
