package com.osf.analytics.model;

import java.util.concurrent.atomic.AtomicLong;

public class ProjectMetric {
    private final AtomicLong totalTasksCreated = new AtomicLong(0);

    public void increment() {
        this.totalTasksCreated.incrementAndGet();
    }

    public long getTotalTasksCreated() {
        return totalTasksCreated.get();
    }
}
