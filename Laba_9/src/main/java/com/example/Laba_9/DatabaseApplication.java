package com.example.Laba_9;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
@SpringBootApplication
public class DatabaseApplication implements CommandLineRunner {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public static void main(String[] args) {
        SpringApplication.run(DatabaseApplication.class, args);
    }
    @Override
    public void run(String... args) {
        runJDBC();
    }
    void runJDBC() {
        jdbcTemplate.execute("DROP TABLE car IF EXISTS");
        jdbcTemplate.execute("CREATE TABLE car(" + "id IDENTITY, model VARCHAR(255), max_speed INT)");
        jdbcTemplate.update("INSERT INTO car (model, max_speed) VALUES ('Chevrolet', 180)");
        jdbcTemplate.update("INSERT INTO car (model, max_speed) VALUES ('Honda', 200)");
        jdbcTemplate.update("INSERT INTO car (model, max_speed) VALUES ('Ford', 220)");
    }
}
