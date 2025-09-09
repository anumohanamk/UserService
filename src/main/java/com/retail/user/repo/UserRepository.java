package com.retail.user.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.retail.user.pojo.Users;

@Repository
public interface UserRepository extends MongoRepository<Users, String>{

}
