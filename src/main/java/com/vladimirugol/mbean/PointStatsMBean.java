package com.vladimirugol.mbean;

public interface PointStatsMBean {
    long getTotalPoints();
    long getMissCount();
    int getConsecutiveMisses();
    void recordPoint(boolean isHit);
    void reset();
}
