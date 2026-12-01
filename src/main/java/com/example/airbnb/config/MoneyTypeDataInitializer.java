package com.example.airbnb.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class MoneyTypeDataInitializer implements CommandLineRunner {
    private final JdbcTemplate jdbcTemplate;

    public MoneyTypeDataInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        jdbcTemplate.update("INSERT IGNORE INTO money_type (id, name, exchange_rate) VALUES " +
                "(1, 'VND', 1), (2, 'USD', 23000)");
    }
}
