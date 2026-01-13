package com.bangvan.authservice.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import org.springframework.stereotype.Repository;

import com.bangvan.authservice.model.Credential;

@Repository
public interface CredentialRepository extends MongoRepository<Credential,String> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    Optional<Credential> findByUsername(String username);

   
    
}
