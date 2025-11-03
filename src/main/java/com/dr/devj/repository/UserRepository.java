package com.dr.devj.repository;

import com.dr.devj.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    // Custom query to find a user by _id, returning only the name field
    @Query(value = "{ '_id': ?0 }", fields = "{ 'name' : 1 }")
    Optional<String> findNameById(String id);
}
