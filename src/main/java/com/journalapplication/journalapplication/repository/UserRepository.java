package com.journalapplication.journalapplication.repository;

import com.journalapplication.journalapplication.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUsername(String username);

    void deleteUserById(String username);
}
