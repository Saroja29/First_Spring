package com.example.First_Spring.repository;


import com.example.First_Spring.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{


}
