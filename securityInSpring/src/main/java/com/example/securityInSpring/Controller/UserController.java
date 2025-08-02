package com.example.securityInSpring.Controller;

import com.example.securityInSpring.Entity.Users;
import com.example.securityInSpring.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("create")
    public Users createUser(@RequestBody Users user){

        return userService.createUser(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody Users user){
      // return userService.verify(user);
        //System.out.println(user);
        return "Success";
    }

}
