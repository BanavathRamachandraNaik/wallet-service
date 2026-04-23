package com.wallet.config;

import java.net.URI;

import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

@Configuration
public class DatabaseConfig {

    @PostConstruct
    public void init() {
        try {
            String databaseUrl = System.getenv("DATABASE_URL");

            if (databaseUrl != null) {
                URI uri = new URI(databaseUrl);

                String userInfo = uri.getUserInfo();
                String username = userInfo.substring(0, userInfo.indexOf(":"));
                String password = userInfo.substring(userInfo.indexOf(":") + 1);

                String jdbcUrl = "jdbc:postgresql://" +
                        uri.getHost() + ":" +
                        uri.getPort() +
                        uri.getPath();

                System.setProperty("spring.datasource.url", jdbcUrl);
                System.setProperty("spring.datasource.username", username);
                System.setProperty("spring.datasource.password", password);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse DATABASE_URL", e);
        }
    }
}