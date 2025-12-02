package com.demo.shardingApplicationExample.service;

import com.demo.shardingApplicationExample.entity.User;
import com.demo.shardingApplicationExample.repository.shard1.UserRepositoryShard1;
import com.demo.shardingApplicationExample.repository.shard2.UserRepositoryShard2;
import com.demo.shardingApplicationExample.router.ShardRouter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServie {

    @Autowired
    private UserRepositoryShard1 userRepositoryShard1;

    @Autowired
    private UserRepositoryShard2 userRepositoryShard2;

    @Autowired
    private ShardRouter router;

    // -------- SAVE USER ----------
    public User saveUser(User user) {

        // shard based on email
        int db = router.getShardId(user.getEmail());

        if (db == 1) {
            return userRepositoryShard1.save(user);
        } else {
            return userRepositoryShard2.save(user);
        }
    }

    // -------- GET USER ----------
    public User getUser(Long id, String email) {

        // routing based on email (consistent)
        int shard = router.getShardId(email);

        if (shard == 1) {
            return userRepositoryShard1.findById(id).orElse(null);
        } else {
            return userRepositoryShard2.findById(id).orElse(null);
        }
    }
}
