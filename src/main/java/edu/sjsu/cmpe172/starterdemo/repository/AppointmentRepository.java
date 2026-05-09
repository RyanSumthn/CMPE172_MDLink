package edu.sjsu.cmpe172.starterdemo.repository;

import edu.sjsu.cmpe172.starterdemo.model.AppointmentNotificationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class AppointmentRepository {
    private final JdbcTemplate jdbc;

    public AppointmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public long createAppointment(long userId, long slotId, long serviceId) {
        String sql = """
                INSERT INTO appointments (creation_time, status, pt_user_id, slot_id, service_id)
                VALUES (datetime('now'), 'CONFIRMED', ?, ?, ?)
                """;

        KeyHolder kh = new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, userId);
            ps.setLong(2, slotId);
            ps.setLong(3, serviceId);
            return ps;
        }, kh);

        Number key = kh.getKey();
        if (key == null) {
            throw new IllegalStateException("No generated appointment_id");
        }
        return key.longValue();
    }

    public AppointmentNotificationContext findNotificationContext(long appointmentId) {
        String sql = """
                SELECT
                    a.appointment_id,
                    u.email AS patient_email,
                    u.first_name || ' ' || u.last_name AS patient_name,
                    p.first_name || ' ' || p.last_name AS provider_name,
                    sv.name AS service_name,
                    s.start_time AS slot_start_time,
                    s.end_time AS slot_end_time
                FROM appointments a
                JOIN users u ON a.pt_user_id = u.user_id
                JOIN availability_slots s ON a.slot_id = s.slot_id
                JOIN providers p ON s.provider_id = p.provider_id
                JOIN services sv ON a.service_id = sv.service_id
                WHERE a.appointment_id = ?
                """;

        return jdbc.queryForObject(sql, (rs, rowNum) ->
                        new AppointmentNotificationContext(
                                rs.getLong("appointment_id"),
                                rs.getString("patient_email"),
                                rs.getString("patient_name"),
                                rs.getString("provider_name"),
                                rs.getString("service_name"),
                                rs.getString("slot_start_time"),
                                rs.getString("slot_end_time")
                        ),
                appointmentId
        );
    }
}