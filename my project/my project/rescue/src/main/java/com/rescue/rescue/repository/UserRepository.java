package com.rescue.rescue.repository;

import com.rescue.rescue.model.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByMobileAndRole(String mobile, String role);
}
