package com.demo.shardingApplicationExample.repository.shard2;

import com.demo.shardingApplicationExample.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositoryShard2 extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);
}
