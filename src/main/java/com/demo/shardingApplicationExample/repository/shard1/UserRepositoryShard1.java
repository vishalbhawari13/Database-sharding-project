package com.demo.shardingApplicationExample.repository.shard1;

import com.demo.shardingApplicationExample.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepositoryShard1 extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);
}
