package edu.sjsu.cmpe172.starterdemo.repository;

import edu.sjsu.cmpe172.starterdemo.model.AvailabilitySlot;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SlotRepository {
    private final JdbcTemplate jdbc;

    public SlotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<AvailabilitySlot> findAvailableSlots(long providerId, String dateIso) {
        String sql = """
                SELECT slot_id, start_time, end_time, status, provider_id
                FROM availability_slots
                WHERE provider_id = ?
                  AND status = 'AVAILABLE'
                  AND date(start_time) = ?
                ORDER BY start_time
                """;

        return jdbc.query(sql, (rs, rowNum) -> new AvailabilitySlot(
                        rs.getLong("slot_id"),
                        rs.getString("start_time"),
                        rs.getString("end_time"),
                        rs.getString("status"),
                        rs.getLong("provider_id")
                ),
                providerId,
                dateIso
        );
    }

    public int markSlotBookedIfAvailable(long slotId) {
        String sql = """
                UPDATE availability_slots
                SET status = 'BOOKED'
                WHERE slot_id = ? AND status = 'AVAILABLE'
                """;
        return jdbc.update(sql, slotId);
    }

    public String findSlotStartTimeById(long slotId) {
        String sql = "SELECT start_time FROM availability_slots WHERE slot_id = ?";
        return jdbc.queryForObject(sql, String.class, slotId);
    }
}