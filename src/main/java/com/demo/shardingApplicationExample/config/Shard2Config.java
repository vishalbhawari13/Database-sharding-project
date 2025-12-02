package com.demo.shardingApplicationExample.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.demo.shardingApplicationExample.repository.shard2",
        entityManagerFactoryRef = "entityManagerFactoryShard2",
        transactionManagerRef = "transactionManagerShard2"
)
public class Shard2Config {

    @Autowired
    @Qualifier("shard2")
    private DataSource shard2DataSource;

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryShard2() {

        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(shard2DataSource);
        emf.setPackagesToScan("com.demo.shardingApplicationExample.entity");
        emf.setPersistenceUnitName("shard2");

        HibernateJpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
        emf.setJpaVendorAdapter(adapter);

        // ⭐ VERY IMPORTANT – Hibernate table creation
        Map<String, Object> props = new HashMap<>();
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        emf.setJpaPropertyMap(props);

        return emf;
    }

    @Bean
    public PlatformTransactionManager transactionManagerShard2() {
        return new JpaTransactionManager(entityManagerFactoryShard2().getObject());
    }
}
