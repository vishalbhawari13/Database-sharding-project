package com.demo.shardingApplicationExample.controller;

import com.demo.shardingApplicationExample.entity.User;
import com.demo.shardingApplicationExample.service.UserServie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServie userServie;

    // -------- SAVE USER ----------
    @PostMapping
    public User save(@RequestBody User user) {
        return userServie.saveUser(user);
    }

    // -------- GET USER ----------
    @GetMapping("/{id}")
    public User getUser(
            @PathVariable Long id,
            @RequestParam String email)   // ⭐ MUST pass email
    {
        return userServie.getUser(id, email);
    }
}
