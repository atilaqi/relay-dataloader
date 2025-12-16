package com.example.relaydataloader.repo;

import com.example.relaydataloader.model.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepo {
    private final List<User> users = List.of(
            new User("1", "Alice"),
            new User("2", "Bob"),
            new User("3", "Carol"),
            new User("4", "Dave"),
            new User("5", "Eve")
    );

    public List<User> findAll() {
        return users;
    }
}