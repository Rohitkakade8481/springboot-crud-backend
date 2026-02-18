package com.tcs.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.crud.model.User;
import com.tcs.crud.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
    private UserRepository repo;

    public User saveUser(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User getUserById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public User updateUser(Long id, User user) {
        User existing = repo.findById(id).orElse(null);
        if(existing != null) {
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            existing.setAge(user.getAge()); 
            return repo.save(existing);
        }
        return null;
    }

    public void  deleteUser(Long id) {
        repo.deleteById(id);

    }

}
