package com.carbon.carbonbackend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.carbon.carbonbackend.model.Register;

public interface RegisterRepository extends MongoRepository<Register, String> {
    Register findByEmail(String email);
}