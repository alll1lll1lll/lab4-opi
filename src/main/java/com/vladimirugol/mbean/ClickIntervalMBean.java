package com.vladimirugol.mbean;

public interface ClickIntervalMBean {
    double getAverageIntervalMs();
    long getClickCount();
    long getLastClickTimestamp();
    void recordClick();
    void reset();
}
