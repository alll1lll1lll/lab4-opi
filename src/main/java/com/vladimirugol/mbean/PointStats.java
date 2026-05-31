package com.vladimirugol.mbean;

import javax.management.MBeanNotificationInfo;
import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PointStats extends NotificationBroadcasterSupport implements PointStatsMBean {

    public static final String NOTIFICATION_TYPE = "com.vladimirugol.mbean.consecutive.misses";

    private final AtomicLong totalPoints = new AtomicLong(0);
    private final AtomicLong missCount = new AtomicLong(0);
    private final AtomicInteger consecutiveMisses = new AtomicInteger(0);
    private long notificationSequence = 0;

    @Override
    public MBeanNotificationInfo[] getNotificationInfo() {
        return new MBeanNotificationInfo[]{
            new MBeanNotificationInfo(
                new String[]{NOTIFICATION_TYPE},
                Notification.class.getName(),
                "Sent when user makes 4 consecutive misses"
            )
        };
    }

    @Override
    public long getTotalPoints() {
        return totalPoints.get();
    }

    @Override
    public long getMissCount() {
        return missCount.get();
    }

    @Override
    public int getConsecutiveMisses() {
        return consecutiveMisses.get();
    }

    @Override
    public synchronized void recordPoint(boolean isHit) {
        totalPoints.incrementAndGet();
        if (!isHit) {
            missCount.incrementAndGet();
            int consecutive = consecutiveMisses.incrementAndGet();
            if (consecutive == 4) {
                Notification notification = new Notification(
                    NOTIFICATION_TYPE,
                    this,
                    ++notificationSequence,
                    System.currentTimeMillis(),
                    "User made 4 consecutive misses! Total misses: " + missCount.get()
                );
                sendNotification(notification);
                consecutiveMisses.set(0);
            }
        } else {
            consecutiveMisses.set(0);
        }
    }

    @Override
    public void reset() {
        totalPoints.set(0);
        missCount.set(0);
        consecutiveMisses.set(0);
    }
}
