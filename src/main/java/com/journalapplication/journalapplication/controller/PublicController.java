package com.journalapplication.journalapplication.controller;

import com.journalapplication.journalapplication.entity.User;
import com.journalapplication.journalapplication.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

/*    @PostMapping("/create")
    public void createUser(@RequestBody User user) {

        userService.saveUser(user);
    }*/

    @PostMapping("/register")
    public void createNewUser(@RequestBody User user) {

        userService.saveNewUser(user);
    }
}
