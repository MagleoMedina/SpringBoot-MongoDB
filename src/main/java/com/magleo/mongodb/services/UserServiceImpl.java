package com.magleo.mongodb.services;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magleo.mongodb.models.UserEntity;
import com.magleo.mongodb.repository.UserRepository;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserEntity> getAllUsers() {
     
        return userRepository.findAll();
    }

    @Override
    public UserEntity getUserById(ObjectId obj) {

        return userRepository.findById(obj).orElseThrow();
    }

    @Override
    public UserEntity saveUser(UserEntity user) {
       return userRepository.save(user);
    }

    @Override
    public void deleteUserById(ObjectId obj) {
     
        userRepository.deleteById(obj);
    }

    @Override
    public UserEntity updateAllUser(UserEntity usr){
    
        List<UserEntity> list = userRepository.findAll();

        for (UserEntity userEntity : list) {
            if(usr.getId().equals(userEntity.getId())){
                userEntity.setName(usr.getName());
                userEntity.setEmail(usr.getEmail());
                userEntity.setAddress(usr.getAddress());
                userEntity.setHobbies(usr.getHobbies());
                userEntity.setAge(usr.getAge());
                userEntity.setActive(usr.getActive());

                return userRepository.save(userEntity);

            }
            
        }
        return null;
    
    }

    @Override
    public List<UserEntity> getUserByName(String name) {
     
        return userRepository.findByName(name);   
    }
    
    }
