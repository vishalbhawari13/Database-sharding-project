package com.demo.shardingApplicationExample.router;


import org.springframework.stereotype.Component;

@Component
public class ShardRouter {

    public int getShardId(String email) {
        return Math.abs(email.hashCode()) % 2 == 0 ? 1 : 2;
    }

}
