package com.example.Laba_9;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CarRepository {
    private final JdbcTemplate jdbcTemplate;

    public CarRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Car> carRowMapper = (rs, rowNum) ->
            new Car(rs.getLong("id"), rs.getString("model"), rs.getInt("max_speed"));

    public Iterable<Car> findAll() {
        return jdbcTemplate.query("SELECT * FROM car", carRowMapper);
    }

    public Optional<Car> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM car WHERE id = ?", carRowMapper, id)
                .stream()
                .findFirst();
    }

    public Car save(Car car) {
        if (car.getId() == null) {
            jdbcTemplate.update("INSERT INTO car (model, max_speed) VALUES (?, ?)",
                    car.getModel(), car.getMaxSpeed());
        } else {
            jdbcTemplate.update("UPDATE car SET model = ?, max_speed = ? WHERE id = ?",
                    car.getModel(), car.getMaxSpeed(), car.getId());
        }
        return car;
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM car WHERE id = ?", id);
    }
}