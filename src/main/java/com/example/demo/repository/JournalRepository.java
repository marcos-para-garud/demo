package com.example.demo.repository;

import com.example.demo.entity.Journal;
import com.example.demo.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;


public interface JournalRepository extends MongoRepository<Journal, String> {
    List<Journal> findByUserId(String userId);

    List<Journal> id(String id);

    Optional<Journal> findByIdAndUserId(String Id, String UserId);
}
