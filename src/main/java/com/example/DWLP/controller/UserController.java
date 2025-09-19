package com.example.DWLP.controller;


import com.example.DWLP.model.User;
import com.example.DWLP.service.Impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserServiceImpl userServiceimpl;


    @GetMapping("/test")
    public String testingServer(){
        return "Server working!";
    }


    // oauthcontroller is handling the task to create the user and save in the db
//    @PostMapping("/createuser")
//    public User createuser(@RequestBody User user){
//
//        userServiceimpl.createUser(user);
//
//
//
//
//        return user;
//    }

    @GetMapping("/{id}")
    public User getUserById(@RequestParam Integer id){
        User user = userServiceimpl.getUser(id);
        return user;
    }


}
