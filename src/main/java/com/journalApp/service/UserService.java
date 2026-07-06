package com.journalApp.service;

import com.journalApp.entity.User;
import com.journalApp.repository.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
@Slf4j
public class UserService {

    @Autowired
    private UserRepo userRepo;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //without using lombak
    //private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public void saveUser(User user) {
        userRepo.save(user);
    }

    public boolean saveNewUser(User user) {
//        try {
//            user.setPassword(passwordEncoder.encode(user.getPassword()));
//            user.setRoles(Arrays.asList("USER"));
//            userRepo.save(user);
//            return true;
//        } catch (Exception e) {
//              log.error("Exception h bhai, {} ke liye ", user.getUserName(), e);
//              log.info("Exception h bhai");
//              log.warn("Exception h bhai");
//              log.debug("Exception h bhai");
//              log.trace("Exception h bhai");
//            return false;
//        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        userRepo.save(user);
        return true;

    }

    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepo.save(user);
    }


    public List<User> getAll(){
        return  userRepo.findAll();
    }

    public Optional<User> getUserById(ObjectId id){
        return userRepo.findById(id);
    }

    public User findByUserName(String userName){
        return userRepo.findByUserName(userName);
    }

    public void deleteUserById(ObjectId id){
        userRepo.deleteById(id);
    }

}
