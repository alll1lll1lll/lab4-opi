package com.vladimirugol.mbean;

import java.util.concurrent.atomic.AtomicLong;

public class ClickInterval implements ClickIntervalMBean {

    private final AtomicLong clickCount = new AtomicLong(0);
    private volatile long lastClickTime = 0;
    private volatile double averageIntervalMs = 0.0;

    @Override
    public double getAverageIntervalMs() {
        return averageIntervalMs;
    }

    @Override
    public long getClickCount() {
        return clickCount.get();
    }

    @Override
    public long getLastClickTimestamp() {
        return lastClickTime;
    }

    @Override
    public synchronized void recordClick() {
        long now = System.currentTimeMillis();
        long count = clickCount.incrementAndGet();
        if (count > 1 && lastClickTime > 0) {
            long interval = now - lastClickTime;
            // Incremental running average: avg_n = avg_(n-1) + (x_n - avg_(n-1)) / (n-1)
            averageIntervalMs = averageIntervalMs + (interval - averageIntervalMs) / (count - 1);
        }
        lastClickTime = now;
    }

    @Override
    public void reset() {
        clickCount.set(0);
        lastClickTime = 0;
        averageIntervalMs = 0.0;
    }
}
