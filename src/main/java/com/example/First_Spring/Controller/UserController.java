package com.example.First_Spring.Controller;

import com.example.First_Spring.Model.User;
import com.example.First_Spring.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService us;

    @GetMapping("/getuser")
    public List<User> get(){

        return us.get();
    }
    @PostMapping("/add")
    public User adduser(@RequestBody User user){
        return us.adduser(user);
    }
}

