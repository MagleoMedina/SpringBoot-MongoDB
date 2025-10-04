package com.magleo.mongodb.services;

import java.util.List;

import org.bson.types.ObjectId;


import com.magleo.mongodb.models.UserEntity;

public interface IUserService {

    List<UserEntity> getAllUsers();
    UserEntity getUserById(ObjectId obj);
    UserEntity saveUser(UserEntity user);
    void deleteUserById(ObjectId obj);
    UserEntity updateAllUser(UserEntity usr);
    List<UserEntity> getUserByName(String name);



}
