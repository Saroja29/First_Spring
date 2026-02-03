package com.example.First_Spring.Service;

import com.example.First_Spring.Model.User;
import com.example.First_Spring.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository ur;

    public List<User> get(){
        return ur.findAll();
    }

    public User adduser(User user) {
        return ur.save(user);
    }
}
