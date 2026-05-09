package edu.sjsu.cmpe172.starterdemo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProviderRepository {
    private final JdbcTemplate jdbc;

    public ProviderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public String findProviderNameBySlotId(long slotId) {
        String sql = """
                SELECT p.first_name || ' ' || p.last_name
                FROM providers p
                JOIN availability_slots s ON p.provider_id = s.provider_id
                WHERE s.slot_id = ?
                """;
        return jdbc.queryForObject(sql, String.class, slotId);
    }
}