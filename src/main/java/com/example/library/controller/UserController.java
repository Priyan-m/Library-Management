package com.example.library.controller;

import com.example.library.dto.CreateUserRequest;
import com.example.library.model.User;
import com.example.library.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService svc;

    public UserController(UserService svc) {
        this.svc = svc;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody CreateUserRequest req) {
        return svc.create(new User(req.getName(), req.getAge(), req.getEmail(), req.getCity()));
    }

    @GetMapping
    public List<User> getAll() {
        return svc.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Integer id) {
        return svc.getById(id);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Integer id, @RequestBody CreateUserRequest req) {
        return svc.update(id, new User(req.getName(), req.getAge(), req.getEmail(), req.getCity()));
    }
}