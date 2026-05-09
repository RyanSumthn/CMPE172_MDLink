package edu.sjsu.cmpe172.starterdemo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ServiceRepository {
    private final JdbcTemplate jdbc;

    public ServiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public String findServiceNameById(long serviceId) {
        String sql = "SELECT name FROM services WHERE service_id = ?";
        return jdbc.queryForObject(sql, String.class, serviceId);
    }
}