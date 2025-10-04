package com.magleo.mongodb.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.magleo.mongodb.models.UserEntity;
import java.util.List;


@Repository
public interface UserRepository  extends MongoRepository <UserEntity, ObjectId>{

    List<UserEntity> findByName(String name);

}
