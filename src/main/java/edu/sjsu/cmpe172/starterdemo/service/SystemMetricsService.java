package edu.sjsu.cmpe172.starterdemo.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class SystemMetricsService {
    private final AtomicLong successfulBookings = new AtomicLong(0);
    private final AtomicLong failedBookings = new AtomicLong(0);
    private final AtomicLong totalBookingLatencyMs = new AtomicLong(0);

    public void recordBookingSuccess(long latencyMs) {
        successfulBookings.incrementAndGet();
        totalBookingLatencyMs.addAndGet(latencyMs);
    }

    public void recordBookingFailure(long latencyMs) {
        failedBookings.incrementAndGet();
        totalBookingLatencyMs.addAndGet(latencyMs);
    }

    public long getSuccessfulBookings() {
        return successfulBookings.get();
    }

    public long getFailedBookings() {
        return failedBookings.get();
    }

    public long getAverageBookingLatencyMs() {
        long totalOps = successfulBookings.get() + failedBookings.get();
        if (totalOps == 0) {
            return 0;
        }
        return totalBookingLatencyMs.get() / totalOps;
    }
}