package com.demo.shardingApplicationExample.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean(name = "shard1")
    public DataSource shard1DataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/db_shard1?createDatabaseIfNotExist=true");
        ds.setUsername("root");
        ds.setPassword("vish123");
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        return ds;
    }

    @Bean(name = "shard2")
    public DataSource shard2DataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/db_shard2?createDatabaseIfNotExist=true");
        ds.setUsername("root");
        ds.setPassword("vish123");
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        return ds;
    }
}
