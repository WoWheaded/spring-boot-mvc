package org.example.springbootmvc.service;

import org.example.springbootmvc.model.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {


    private final Map<Long, User> userMap;
    private final AtomicLong idCounter;

    public UserService() {
        this.userMap = new HashMap<>();
        this.idCounter = new AtomicLong();
    }

    public User createUser(User user) {
        if (user.id() != null) {
            throw new IllegalArgumentException("User with id " + user.id() + " already exists");
        }
        if (user.pets() != null && !user.pets().isEmpty()) {
            throw new IllegalArgumentException("User must dont have pets");
        }
        var id = idCounter.incrementAndGet();
        var createdUser = new User(
                id,
                user.name(),
                user.email(),
                user.age(),
                new ArrayList<>()
        );
        userMap.put(id, createdUser);
        return createdUser;
    }

    public User getUser(Long id) {
        if (!userMap.containsKey(id)) {
            throw new NoSuchElementException("User with id " + id + " does not exist");
        }
        return userMap.get(id);
    }

    public User updateUser(User user) {
        if (user.id() == null) {
            throw new IllegalArgumentException("Users id does not exist");
        }
        if (!userMap.containsKey(user.id())) {
            throw new NoSuchElementException("User with id " + user.id() + " does not exist");
        }
        userMap.put(user.id(), user);
        return user;
    }

    public void deleteUser(Long id) {
        User removed = userMap.remove(id);
        if (removed == null) {
            throw new NoSuchElementException("User with id " + id + " not found");
        }
    }

    public List<User> getAllUsers() {
        return userMap.values().stream().toList();
    }
}
