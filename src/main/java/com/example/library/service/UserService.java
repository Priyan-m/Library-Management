package com.example.library.service;

import com.example.library.exception.ResourceNotFoundException;
import com.example.library.model.User;
import com.example.library.repo.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public User create(User u) { return repo.save(u); }
    public List<User> getAll() { return repo.findAll(); }

    public User getById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public User update(Integer id, User updated) {
        User u = getById(id);
        u.setName(updated.getName());
        u.setAge(updated.getAge());
        u.setEmail(updated.getEmail());
        u.setCity(updated.getCity());
        return repo.save(u);
    }

    public void delete(Integer id) { repo.delete(getById(id)); }
}
