package com.alsocraxy.Spring_Security_demo.service;

import com.alsocraxy.Spring_Security_demo.dao.UserRepo;
import com.alsocraxy.Spring_Security_demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public User saveUser(User user){

        return repo.save(user);
    }
}
