package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.model.HealthResponse;
import edu.sjsu.cmpe172.starterdemo.service.SystemMetricsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
public class HealthController {
    private static final Logger log = LoggerFactory.getLogger(HealthController.class);

    private final JdbcTemplate jdbcTemplate;
    private final SystemMetricsService metricsService;

    @Value("${mock.notification.url:}")
    private String notificationUrl;

    public HealthController(JdbcTemplate jdbcTemplate, SystemMetricsService metricsService) {
        this.jdbcTemplate = jdbcTemplate;
        this.metricsService = metricsService;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        String databaseStatus = "UP";
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        } catch (Exception e) {
            databaseStatus = "DOWN";
            log.error("Health check database probe failed", e);
        }

        String notificationConfigStatus = (notificationUrl != null && !notificationUrl.isBlank()) ? "SET" : "MISSING";
        String overallStatus = ("UP".equals(databaseStatus) && "SET".equals(notificationConfigStatus)) ? "UP" : "DOWN";

        log.info("Health check requested: status={}, database={}, notificationConfig={}",
                overallStatus, databaseStatus, notificationConfigStatus);

        return new HealthResponse(
                overallStatus,
                databaseStatus,
                notificationConfigStatus,
                metricsService.getSuccessfulBookings(),
                metricsService.getFailedBookings(),
                metricsService.getAverageBookingLatencyMs(),
                OffsetDateTime.now().toString()
        );
    }
}